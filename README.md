# Spring Project ebike EvalEbike - Integration 4 - Team 1

## Authors:
**Team:** 1

**Team Members:** 
- Tanguy Garaedts

- Alexandru Primac

- Artiom Varvarenko

- Maria Alexandra Miron Gavril

- Tom Van Meel

**Class:** ACS201

**Academic Year:** 2025

---

## Domain Explanation 
### Domain Overview:
This project outlines the core structure of the system, which manages electric bikes, their users, and testing procedures. It defines key components, their attributes, and how they interact.

### The system revolves around:
1. **Data Handling**:
   - Real-time test data storage and measurement units.

2. **Users**:
   - Customers, Technicians, Admins, SuperAdmins.

3. **Bikes**:
   - Customer Bikes, Batteries, Motors, GearSystem.

4. **Testing**:
   - Performance, Battery, Safety, functional operations, visual inspection, test types.

5. **Location**:
   - Workshops, Test Centers

---
## User Roles Explanation
### Customer:
The customers have the possibility to add a new personal bike, edit or delete it. 
In the bike details page the customer has access to a list of reports for his bike. 
Here the customer can view the QR Code, download the report as PDF and compare his report to another one. 
```
/customer/bikes
/customer/add-bike
/customer-bikes/{id}
/customer-bikes/{id}/edit
/reports/{id}
/reports/{id}/qrcode
/reports/compare
```
### Technician:
The technicians are responsible for creating and editing a new bike model, view accounts, and the most important part, they can view and create new tests.
```
/bikes
/bikes/add
/bikes/{id}
/bikes/{id}/edit
/tests
/tests/{id}
/tests/create
```
### Admins:
The admins have the possibility to view the bikes models, tests, accounts, create a new technician and promote a technician to the rank of admin and they can also have access to the error page of the test bench. The admin role is one of supervision for the entire system.
```
/bikes
/bikes/{id}
/tests
/tests/{id}
/admin-technician/create-technician
/admin-technician/promote-technician
/errorlog/list
```
### SuperAdmins:
The SuperAdmins have access to everything listed above plus a few extra features such as viewing and editing a location and adding a new one. 
```
/location-all
/location/create
```

---

## Instructions to Run the Project : http://evalebike-team1.duckdns.org/
### Prerequisites:
1. **Java 21**

### Steps:
1. Clone the repository:
   https://gitlab.com/kdg-ti/integration-4/2024-2025/team-1/spring-project-ebike.git

#### There are 2 ways to run this project:
1. First Way

   - Go to docker-compose-dev.yaml file and run it
   - Then you can run the project (Intellij UI)
   

2. Second Way
   - Run in terminal 
```bash
./gradlew bootJar
   ```
   - Rename .jar from build/libs to app.jar
   - Move app.jar into main directory (spring project ebike) make sure its on the same level as docker-compose.yaml file
   - Run in terminal 
```bash
docker compose up --build
   ```

---

#### Support and Contact

- tanguy.geraedts@student.kdg.be
- mariaalexandra.mirongavril@student.kdg.be
- artiom.varvarenko@student.kdg.be
- tom.vanmeel@student.kdg.be
- alexandru.primac@student.kdg.be