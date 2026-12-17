# Build and Deployment Guide (API Tester)

This guide covers setting up the database, building the application via Maven, and deploying/running on Apache Tomcat 9 or embedded Tomcat.

## 1. Prerequisites
- **Java**: OpenJDK 8 (managed via SDKMAN)
- **Maven**: Apache Maven 3.6+
- **PostgreSQL**: Running locally on port `5432`
- **Apache Tomcat**: Version 9.0.40+ (located at `~/.sdkman/candidates/tomcat/9.0.40/`)

---

## 2. Database Setup
1. Log in to PostgreSQL:
   ```bash
   psql -U postgres
   ```
2. Create the `api_tester` database:
   ```sql
   CREATE DATABASE api_tester;
   ```
3. Run the versioned database migration scripts (`V1` and `V2`):
   ```bash
   psql -U postgres -d api_tester -f src/main/resources/db/migration/V1__init_schema.sql
   psql -U postgres -d api_tester -f src/main/resources/db/migration/V2__create_api_profiles.sql
   ```

---

## 3. Building the Application
Run Maven clean package to generate the executable WAR package:
```bash
mvn clean package
```
The compiled WAR file will be located at `target/api-tester-1.0.0.war`.

---

## 4. Running & Deployment

### Option A: Run via Spring Boot Embedded Tomcat (Development / Local)
```bash
mvn spring-boot:run
```
Access the application at: `http://localhost:8080`

### Option B: Deploy to Apache Tomcat 9 Server
1. Copy the built WAR file to Tomcat's `webapps` directory (or configure Tomcat manager):
   ```bash
   cp target/api-tester-1.0.0.war ~/.sdkman/candidates/tomcat/current/webapps/api-tester.war
   ```
2. Start or restart Tomcat:
   ```bash
   ~/.sdkman/candidates/tomcat/current/bin/startup.sh
   ```
3. Access the application at: `http://localhost:8080/api-tester`
