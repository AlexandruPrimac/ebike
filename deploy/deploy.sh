#!/bin/bash
# ===================================
# E-Bike Test Bench Deployment Script
# Author: artiom
# Date: 14/05/2025
# Description: Deploys the application to Azure
# ===================================

set -e

# Variables
RESOURCE_GROUP="evalebike-rg"
LOCATION="westeurope"
VM_NAME="evalebike-vm"
VM_SIZE="Standard_B2s"
POSTGRESQL_SERVER="evalebike-db"
POSTGRESQL_USERNAME="$DB_USERNAME" # GitLab variable
POSTGRESQL_PASSWORD="$DB_PASSWORD" # GitLab variable
IMAGE="Ubuntu2204"
APP_NAME="spring-project-ebike"
JAR_FILE="../build/libs/*.jar"

echo "Starting deployment process..."

# Create Resource Group
echo "Creating resource group..."
az group create --name $RESOURCE_GROUP --location $LOCATION

# Create PostgreSQL server
echo "Creating PostgreSQL server..."
az postgres server create \
  --resource-group $RESOURCE_GROUP \
  --name $POSTGRESQL_SERVER \
  --location $LOCATION \
  --admin-user $POSTGRESQL_USERNAME \
  --admin-password $POSTGRESQL_PASSWORD \
  --sku-name GP_Gen5_2 \
  --version 14

# Create a firewall rule for the app to connect
echo "Creating firewall rule for app access..."
az postgres server firewall-rule create \
  --resource-group $RESOURCE_GROUP \
  --server $POSTGRESQL_SERVER \
  --name "AllowAppAccess" \
  --start-ip-address 0.0.0.0 \
  --end-ip-address 255.255.255.255

# Create a virtual machine
echo "Creating virtual machine..."
az vm create \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --image $IMAGE \
  --admin-username azureuser \
  --generate-ssh-keys \
  --size $VM_SIZE \
  --public-ip-sku Standard

# Get the VM IP address
VM_IP=$(az vm show -d -g $RESOURCE_GROUP -n $VM_NAME --query publicIps -o tsv)
echo "VM created with IP: $VM_IP"

# Save IP to a file for DuckDNS update
echo $VM_IP > vm_ip.txt

# Update DuckDNS
echo "Updating DuckDNS..."
curl "https://www.duckdns.org/update?domains=$DUCKDNS_DOMAIN&token=$DUCKDNS_TOKEN&ip=$VM_IP"

# Set up the VM
echo "Setting up the VM..."
ssh -o StrictHostKeyChecking=no azureuser@$VM_IP << 'EOF'
    # Update packages
    sudo apt-get update
    sudo apt-get install -y openjdk-21-jre nginx certbot python3-certbot-nginx

    # Configure Nginx for HTTP to HTTPS redirect
    sudo bash -c 'cat > /etc/nginx/sites-available/evalebike << NGINXCONFIG
server {
    listen 80;
    server_name evalebike.duckdns.org;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
NGINXCONFIG'

    # Enable the configuration
    sudo ln -sf /etc/nginx/sites-available/evalebike /etc/nginx/sites-enabled/
    sudo nginx -t
    sudo systemctl restart nginx

    # Install certbot and get SSL certificate
    sudo certbot --nginx -d evalebike.duckdns.org --non-interactive --agree-tos -m your-email@example.com

    # Create application directory
    sudo mkdir -p /opt/evalebike
    sudo chown azureuser:azureuser /opt/evalebike
EOF

# Copy the application JAR to VM
echo "Copying application JAR..."
scp -o StrictHostKeyChecking=no $JAR_FILE azureuser@$VM_IP:/opt/evalebike/app.jar

# Create a systemd service for the application
echo "Creating systemd service..."
ssh -o StrictHostKeyChecking=no azureuser@$VM_IP << EOF
    sudo bash -c 'cat > /etc/systemd/system/evalebike.service << SERVICECONFIG
[Unit]
Description=E-Bike Test Bench Spring Boot Application
After=network.target

[Service]
Type=simple
User=azureuser
WorkingDirectory=/opt/evalebike
ExecStart=/usr/bin/java -jar /opt/evalebike/app.jar --spring.profiles.active=production --spring.datasource.url=jdbc:postgresql://$POSTGRESQL_SERVER.postgres.database.azure.com:5432/app_dev --spring.datasource.username=$POSTGRESQL_USERNAME@$POSTGRESQL_SERVER --spring.datasource.password=$POSTGRESQL_PASSWORD
Restart=on-failure

[Install]
WantedBy=multi-user.target
SERVICECONFIG'

    # Create a script to update DuckDNS regularly
    cat > /opt/evalebike/update-duckdns.sh << DUCKDNSSCRIPT
#!/bin/bash
curl "https://www.duckdns.org/update?domains=$DUCKDNS_DOMAIN&token=$DUCKDNS_TOKEN"
DUCKDNSSCRIPT

    chmod +x /opt/evalebike/update-duckdns.sh

    # Add a cron job to update DuckDNS every 5 minutes
    (crontab -l 2>/dev/null; echo "*/5 * * * * /opt/evalebike/update-duckdns.sh") | crontab -

    # Enable and start the service
    sudo systemctl daemon-reload
    sudo systemctl enable evalebike
    sudo systemctl start evalebike

    # Configure firewall
    sudo ufw allow ssh
    sudo ufw allow http
    sudo ufw allow https
    sudo ufw --force enable
EOF

echo "Deployment completed successfully."