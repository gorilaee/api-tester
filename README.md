# API Tester Web Application

A lightweight, profile-based web application for testing API endpoints. Built with Spring Boot 2, Thymeleaf, Spring Security, Spring Data JPA, and PostgreSQL, styled with local AdminLTE 3 for offline compatibility, and deployable on Apache Tomcat 9.

---

## Core Features (Milestone 1 & 2)
- **User Authentication**: Secure registration, login, and session management powered by Spring Security and BCrypt.
- **API Profile Management**: Full CRUD operations for API profiles (endpoint URLs, HTTP methods, headers, and JSON request templates) scoped per user.
- **JSON Template Validation**: Client-side (JavaScript) and server-side (Jackson) JSON syntax validation for request templates.
- **Custom Error Handling**: Professional AdminLTE-styled error pages (403, 404, 500, error) replacing default whitelabel pages.
- **AdminLTE Dashboard**: Professional administrative dashboard interface.
- **Offline-Ready UI**: Fully vendored local Bootstrap 4, AdminLTE, and FontAwesome assets (no CDN dependency).
- **Database Persistence**: Spring Data JPA connected to PostgreSQL (`api_tester`) using versioned SQL migration scripts (`V1` & `V2`).

---

## Tech Stack
- **Backend**: Java 8 (OpenJDK via SDKMAN), Spring Boot 2.7.18, Spring Security, Spring Data JPA
- **Database**: PostgreSQL (`localhost:5432`)
- **Frontend / UI**: Thymeleaf, AdminLTE 3 (local assets)
- **Build & Server**: Apache Maven, Apache Tomcat 9
- **Utilities**: Lombok

---

## Milestones & Project Roadmap

- **Milestone 1: Foundation & Authentication** ✅ (Completed)
  - Spring Boot 2.7.18, Spring Security, database-backed users (`users` table), login/register flows.
  - Local AdminLTE 3 UI integration and versioned SQL migration `V1__init_schema.sql`.
- **Milestone 2: API Profile Management** ✅ (Completed)
  - Full CRUD operations for API profiles (`api_profiles` table, linked securely to users).
  - Client-side and server-side JSON template format validation.
  - Custom AdminLTE error pages (`403`, `404`, `500`, `error`).
- **Milestone 3: Dynamic JSON Form Generator & HTTP Request Execution Engine** 🔄 (Upcoming)
  - Dynamic interactive form field generation from JSON request templates.
  - Executing actual HTTP test requests (GET, POST, PUT, DELETE, PATCH) with headers and JSON payloads.
- **Milestone 4: Execution History Logs & Polish** ⏳ (Planned)
  - Execution history logging and response inspection.
  - Final documentation polish and v2 roadmap.

---

## Getting Started & Local Setup

### 1. Prerequisites
Ensure you have the following installed on your machine:
- Java 8 (e.g., via SDKMAN)
- Apache Maven 3.6+
- PostgreSQL server (running and accessible at `localhost:5432`)
- Apache Tomcat 9.0.40+

### 2. Clone Repository
```bash
git clone <repository-url> api-tester
cd api-tester
```

### 3. Setup Database
1. Connect to PostgreSQL:
   ```bash
   psql -h localhost -U postgres
   ```
2. Create the database:
   ```sql
   CREATE DATABASE api_tester;
   ```
3. Apply the database migration scripts:
   ```bash
   psql -h localhost -U postgres -d api_tester -f src/main/resources/db/migration/V1__init_schema.sql
   psql -h localhost -U postgres -d api_tester -f src/main/resources/db/migration/V2__create_api_profiles.sql
   ```

### 4. Build the Application
Compile and package the application into a WAR file using Maven:
```bash
mvn clean package -DskipTests
```

### 5. Run & Deploy

#### Option A: Deploy to Apache Tomcat 9 (Recommended for Production/Local Tomcat Test)
1. Copy the compiled WAR to Tomcat's `webapps` directory:
   ```bash
   cp target/api-tester-1.0.0.war ~/.sdkman/candidates/tomcat/9.0.40/webapps/api-tester.war
   ```
2. Start Tomcat:
   ```bash
   ~/.sdkman/candidates/tomcat/9.0.40/bin/startup.sh
   ```
3. Open your browser and navigate to:
   `http://localhost:8080/api-tester`

#### Option B: Run via Spring Boot Embedded Tomcat (Development)
```bash
mvn spring-boot:run
```
Access the application at: `http://localhost:8080`

---

## Usage
1. Open `http://localhost:8080/api-tester/login`.
2. Click **"Register a new membership"** to create a user account.
3. Log in with your new credentials to access the dashboard.

---

## Milestones & Project Roadmap

- **Milestone 1: Foundation & Authentication** ✅ (Completed)
  - Spring Boot 2.7.18, Spring Security, database-backed users (`users` table), login/register flows.
  - Local AdminLTE 3 UI integration and versioned SQL migration `V1__init_schema.sql`.
- **Milestone 2: API Profile Management** ✅ (Completed)
  - Full CRUD operations for API profiles (`api_profiles` table, linked securely to users).
  - Client-side and server-side JSON template format validation.
  - Custom AdminLTE error pages (`403`, `404`, `500`, `error`).
- **Milestone 3: Dynamic JSON Form Generator & HTTP Request Execution Engine** 🔄 (Upcoming)
  - Dynamic interactive form field generation from JSON request templates.
  - Executing actual HTTP test requests (GET, POST, PUT, DELETE, PATCH) with headers and JSON payloads.
- **Milestone 4: Execution History Logs & Polish** ⏳ (Planned)
  - Execution history logging and response inspection.
  - Final documentation polish and v2 roadmap.
