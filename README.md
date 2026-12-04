# CareerTrack - Core Java Ant Project (NetBeans 8)

**Maven removed. Spring Boot not used.** Core Java 8 + Swing + JDBC + MySQL.

## Open in your existing NetBeans 8
1. Extract this ZIP.
2. NetBeans: File > Open Project > select the extracted `CareerTrack_Ant_NetBeans8` folder (it contains `build.xml` and `nbproject`).
3. Add MySQL JDBC driver: copy `mysql-connector-j-8.0.33.jar` from your old project's Dependencies / local Maven cache into this project's `lib` folder. In the old NetBeans project, right-click the connector JAR > Properties may show its location. Common Windows cache path: `C:\Users\YOUR_WINDOWS_USER\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar`.
4. SQLyog: run the SQL statements from `database.sql` to create the `careertrack` database and table.
5. Open `src/main/java/careertrack/db/DBConnection.java` and replace `YOUR_MYSQL_PASSWORD` with your MySQL password.
6. Right-click project > Clean and Build > Run. Main class: `careertrack.Main`.

If NetBeans doesn't detect the project, create File > New Project > Java with Ant > Java Application and then copy the `careertrack` source package from this ZIP into Source Packages; add the JDBC JAR through Libraries > Add JAR/Folder.

## Features
- Add / view / update / delete job application entries
- Status filtering and company/role search
- Company, role, location, salary, dates and notes
- Swing desktop GUI, JDBC PreparedStatement, MySQL

## Resume
CareerTrack – Job Application Tracker | Core Java, Swing, JDBC, MySQL
- Developed a desktop application to track job applications and recruitment status.
- Implemented CRUD operations using JDBC PreparedStatement.
- Designed MySQL storage and Swing UI with status filter and search.
