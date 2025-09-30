# Campus Recruitment Management System (CRMS)

A Java Swing desktop application to manage campus placements. It supports student registration/login, job applications, and admin management of companies and applications. The app uses MySQL for data storage via JDBC.

## Tech Stack
- Java (Swing)
- MySQL
- JDBC (MySQL Connector/J)
- Project layout compatible with Eclipse (.project, .classpath)

## Project Structure
```
CampusRecruitmentManagementSystem/
├─ src/
│  ├─ app/                  # Entry point (`Main.java`)
│  ├─ db/                   # Database connection helper (`DBConnection.java`)
│  ├─ dao/                  # Data Access Objects (AdminDAO, StudentDAO, CompanyDAO, ApplicationDAO)
│  ├─ models/               # POJOs (Admin, Student, Company, Application)
│  └─ ui/                   # Swing UI (MainLogin, AdminLoginForm, StudentLoginForm, StudentRegistrationForm, Dashboards)
├─ bin/                     # Compiled classes (Eclipse output)
├─ database.sql             # SQL schema + seed data
├─ .project / .classpath    # Eclipse metadata
└─ README.md
```

## Prerequisites
- JDK 8 or later (recommended JDK 11+)
- MySQL Server 5.7+ (or MySQL 8)
- MySQL Connector/J (JDBC driver JAR)
  - Example: `mysql-connector-j-8.x.x.jar`

## Database Setup
1. Start MySQL and create schema + seed data using `database.sql`:
   - File: `database.sql`
   - It creates database `crms_db` and tables: `students`, `companies`, `applications`, `admins`.
   - It seeds an admin: username `admin`, password `admin123`.
2. Run the script e.g. via MySQL CLI or a GUI:
   ```sql
   SOURCE path/to/database.sql;
   ```

## Configure Database Connection
- File: `src/db/DBConnection.java`
- Default configuration (change to match your local environment):
  - URL: `jdbc:mysql://localhost:3306/crms_db`
  - USER: `root`
  - PASSWORD: `363364`
- If your MySQL credentials differ, update the USER and PASSWORD constants before running.

## Running the Application

### Option A: Run in Eclipse (recommended)
1. File > Import > Existing Projects into Workspace, select the project directory.
2. Add MySQL Connector/J to the Build Path:
   - Right-click project > Build Path > Configure Build Path… > Libraries > Add External JARs…
   - Choose `mysql-connector-j-8.x.x.jar`.
3. Run the main class:
   - `src/app/Main.java` (entry point launching `ui.MainLogin`).

 
 

## Default Roles and Credentials
- Admin (seeded in `database.sql`):
  - Username: `admin`
  - Password: `admin123`
- Students: register via `Student Registration` in the UI to create credentials.

## Features
- Main entry: `ui.MainLogin` with navigation to:
  - Admin Login (`ui.AdminLoginForm`) → Admin Dashboard (`ui.AdminDashboard`)
  - Student Login (`ui.StudentLoginForm`) → Student Dashboard (`ui.StudentDashboard`)
  - Student Registration (`ui.StudentRegistrationForm`)
- Admin can manage companies and view/manage applications.
- Students can register, log in, view eligible companies, and apply.

## Notes
- Ensure MySQL service is running and reachable at the configured host/port.
- If you change DB name/host/port/credentials, update `DBConnection.java` accordingly.
- Make sure the JDBC driver matches your MySQL major version (8.x driver recommended for MySQL 8).

## Troubleshooting
- ClassNotFoundException: `com.mysql.cj.jdbc.Driver`
  - The MySQL Connector/J JAR is missing from the classpath. Add it to Eclipse Build Path or the `-cp` argument.
- SQLNonTransientConnectionException: cannot connect to `localhost:3306`
  - Verify MySQL is running, port is correct, and the `crms_db` database exists (run `database.sql`).
- Authentication failures
  - Confirm `USER`/`PASSWORD` in `DBConnection.java` match your MySQL credentials.

 