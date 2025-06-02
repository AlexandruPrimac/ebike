#!/usr/bin/env bash
# ============================================================
#  E-Bike Test Bench – Azure deployment script
#  Author:  artiom
#  Updated: 19 May 2025   – switch to PostgreSQL Flexible Server
# ============================================================

set -euo pipefail

# ------------------------------------------------------------------
# Config – override any of these with CI/CD variables if you like
# ------------------------------------------------------------------
RESOURCE_GROUP="evalebike-rg"
LOCATION="westeurope"

# VM
VM_NAME="evalebike-vm"
VM_SIZE="Standard_B2s"
IMAGE="Ubuntu2204"

# PostgreSQL Flexible Server  (‼ flexible, NOT single-server)
PG_SERVER="evalebike-flex"                # must be globally unique
PG_ADMIN="${DB_USERNAME:?DB_USERNAME unset}"
PG_PASSWORD="${DB_PASSWORD:?DB_PASSWORD unset}"
PG_SKU="Standard_B1ms"                    # 1 vCore, 2 GiB RAM
PG_VERSION="15"

# Spring app
JAR_FILE="../build/libs/*.jar"            # produced by the CI build

# DuckDNS
DUCKDNS_DOMAIN="${DUCKDNS_DOMAIN:?unset}"
DUCKDNS_TOKEN="${DUCKDNS_TOKEN:?unset}"

echo "▶ Starting Azure deployment …"

# ------------------------------------------------------------------
# 1. Resource-group
# ------------------------------------------------------------------
echo "▶ Creating / updating resource-group $RESOURCE_GROUP"
az group create --name "$RESOURCE_GROUP" --location "$LOCATION"

# ------------------------------------------------------------------
# 2. PostgreSQL Flexible Server
# ------------------------------------------------------------------
echo "▶ Provisioning PostgreSQL Flexible Server $PG_SERVER"
az postgres flexible-server create \
  --name "$PG_SERVER" \
  --resource-group "$RESOURCE_GROUP" \
  --location "$LOCATION" \
  --admin-user "$PG_ADMIN" \
  --admin-password "$PG_PASSWORD" \
  --sku-name "$PG_SKU" \
  --version "$PG_VERSION" \
  --storage-size 32768 \           # 32 GiB
  --public-access 0.0.0.0          # open for now – tighten later

echo "▶ Opening firewall for the whole Internet (demo only!)"
az postgres flexible-server firewall-rule create \
  --resource-group "$RESOURCE_GROUP" \
  --name "$PG_SERVER" \
  --rule-name AllowAll \
  --start-ip-address 0.0.0.0 \
  --end-ip-address 255.255.255.255

# ------------------------------------------------------------------
# 3. VM
# ------------------------------------------------------------------
echo "▶ Creating VM $VM_NAME ($VM_SIZE)"
az vm create \
  --resource-group "$RESOURCE_GROUP" \
  --name "$VM_NAME" \
  --image "$IMAGE" \
  --admin-username azureuser \
  --generate-ssh-keys \
  --size "$VM_SIZE" \
  --public-ip-sku Standard

VM_IP=$(az vm show -d -g "$RESOURCE_GROUP" -n "$VM_NAME" --query publicIps -o tsv)
echo "   VM public IP → $VM_IP"
echo "$VM_IP" > vm_ip.txt          # CI artifact for later stages

# ------------------------------------------------------------------
# 4. DuckDNS  (dynamic DNS)
# ------------------------------------------------------------------
echo "▶ Updating DuckDNS → https://$DUCKDNS_DOMAIN.duckdns.org"
curl -s "https://www.duckdns.org/update?domains=${DUCKDNS_DOMAIN}&token=${DUCKDNS_TOKEN}&ip=${VM_IP}"

# ------------------------------------------------------------------
# 5. VM bootstrap (packages + nginx + certbot + systemd service)
# ------------------------------------------------------------------
echo "▶ Bootstrapping VM via SSH"
ssh -o StrictHostKeyChecking=no azureuser@"$VM_IP" << 'EOF'
  set -e

  sudo apt-get update
  sudo apt-get install -y openjdk-21-jre nginx certbot python3-certbot-nginx

  # ---------- Nginx (reverse-proxy) ----------
  sudo tee /etc/nginx/sites-available/evalebike >/dev/null << 'NGINX'
server {
    listen 80;
    server_name evalebike.duckdns.org;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host \$host;
        proxy_set_header X-Real-IP \$remote_addr;
    }
}
NGINX
  sudo ln -sf /etc/nginx/sites-available/evalebike /etc/nginx/sites-enabled/
  sudo nginx -t
  sudo systemctl restart nginx

  # ---------- SSL (Let’s Encrypt) ----------
  sudo certbot --nginx --non-interactive --agree-tos \
       -d evalebike.duckdns.org -m your-email@example.com

  # ---------- App folder ----------
  sudo mkdir -p /opt/evalebike
  sudo chown azureuser:azureuser /opt/evalebike
EOF

# ------------------------------------------------------------------
# 6. Copy Spring Boot JAR
# ------------------------------------------------------------------
echo "▶ Copying Spring Boot JAR to VM"
scp -o StrictHostKeyChecking=no $JAR_FILE azureuser@"$VM_IP":/opt/evalebike/app.jar

  # ------------------------------------------------------------------
# 7. systemd service + DuckDNS cron
# ------------------------------------------------------------------
echo "▶ Creating systemd service and cron job"
ssh -o StrictHostKeyChecking=no azureuser@"$VM_IP" << EOF
  set -e

  sudo tee /etc/systemd/system/evalebike.service >/dev/null << 'SERVICE'
[Unit]
Description=E-Bike Spring Boot API
After=network.target

[Service]
Type=simple
User=artiom
WorkingDirectory=/opt/evalebike
ExecStart=/usr/bin/java -jar /opt/evalebike/app.jar \
  --spring.profiles.active=production \
  --spring.datasource.url=jdbc:postgresql://$PG_SERVER.postgres.database.azure.com:5432/app_dev \
  --spring.datasource.username=$PG_ADMIN@$PG_SERVER \
  --spring.datasource.password=$PG_PASSWORD
Restart=on-failure

[Install]
WantedBy=multi-user.target
SERVICE

  # DuckDNS refresh script
  cat >/opt/evalebike/update-duckdns.sh << DUCK
#!/usr/bin/env bash
curl -s "https://www.duckdns.org/update?domains=${DUCKDNS_DOMAIN}&token=${DUCKDNS_TOKEN}"
DUCK
  chmod +x /opt/evalebike/update-duckdns.sh
  (crontab -l 2>/dev/null; echo "*/5 * * * * /opt/evalebike/update-duckdns.sh") | crontab -

  sudo systemctl daemon-reload
  sudo systemctl enable evalebike
  sudo systemctl start evalebike

  # ---------- UFW ----------
  sudo ufw allow ssh
  sudo ufw allow http
  sudo ufw allow https
  sudo ufw --force enable
EOF

echo "✅ Deployment finished – visit https://$DUCKDNS_DOMAIN.duckdns.org"
