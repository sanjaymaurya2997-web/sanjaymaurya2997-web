# Student Management System (Java + MySQL)

## Features
- Student add, view, update, delete (CRUD)
- Roll number, name, email, phone, course, semester, gender, address
- Search by roll number, name, or course
- Swing desktop GUI, JDBC database connection, input validation
- PreparedStatement queries to reduce SQL injection risk

## Requirements
- JDK 17+
- MySQL Server 8+
- Apache Maven 3.8+
- IDE: IntelliJ IDEA / Eclipse / VS Code (Java extensions)

## Setup (Windows / Linux)
1. MySQL Server start karein.
2. MySQL Workbench ya command line kholkar `database/student_management.sql` execute karein.
   Example command: `mysql -u root -p < database/student_management.sql`
3. `src/main/java/com/college/sms/DBConnection.java` me default password `your_password` ko apne MySQL password se replace karein.
   Better: environment variables set karein:
   - `SMS_DB_URL` (optional; default localhost URL)
   - `SMS_DB_USER` (default root)
   - `SMS_DB_PASSWORD` (your MySQL password)
4. Project root folder me terminal kholein aur run karein:
   `mvn clean compile exec:java`
5. GUI window open hogi. Add / Search / Update / Delete buttons test karein.

## IntelliJ IDEA
- File > Open > project ka `pom.xml` select karein.
- Maven dependencies load hone dein.
- Database SQL script run karein.
- DB password set karein.
- Maven panel > Plugins > exec > exec:java, ya terminal command chalayein.

## Eclipse
- File > Import > Existing Maven Projects.
- Project folder select karke Finish.
- SQL script execute karein; DB password set karein.
- Run As > Maven build... > Goals: `clean compile exec:java`.

## Project structure
```
StudentManagementSystem/
|-- pom.xml
|-- README_HINDI.md
|-- database/
|   `-- student_management.sql
`-- src/main/java/com/college/sms/
    |-- Main.java
    |-- DBConnection.java
    |-- Student.java
    |-- StudentDAO.java
    `-- StudentManagementFrame.java
```

## Common errors
- `Access denied for user`: username/password check karein.
- `Unknown database`: SQL script execute karein.
- `Communications link failure`: MySQL service start karein; port 3306 check karein.
- `Duplicate entry`: Roll number unique hona chahiye.
- `mvn is not recognized`: Maven install/PATH configure karein, ya IDE ke Maven panel se run karein.

## College submission me include karein
- Title page, certificate/declaration (college format ke hisab se)
- Abstract, objectives, hardware/software requirements
- ER diagram: STUDENTS table (primary key: id; unique: roll_no)
- DFD / flowchart, screenshots, test cases
- Source code, database script, conclusion, future scope

Note: Ye academic starter project hai. Production use ke liye authentication, role-based access, backups, audit logs, and stronger validation add karein.