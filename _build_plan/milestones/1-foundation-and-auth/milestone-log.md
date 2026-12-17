# Milestone 1 Log — Foundation, Auth, AdminLTE Layout & Initial Docs

## What's new in the app
- **User Authentication**: Secure sign-up and log-in pages backed by Spring Security and hashed credentials.
- **AdminLTE Dashboard**: A professional administrative dashboard layout with sidebar navigation and user session handling.
- **Offline-Ready UI**: Fully bundled local AdminLTE and Bootstrap assets requiring no external CDN access.
- **Build & Deployment Documentation**: Comprehensive setup, build, and Tomcat 9 deployment instructions.

## Implementation details
- **What was built**:
  - `pom.xml`: Spring Boot 2.7.18 configuration with Web, Thymeleaf, Security, JPA, PostgreSQL, Lombok, and Tomcat WAR support.
  - `application.yml`: PostgreSQL datasource configuration (`api_tester`), JPA settings (`ddl-auto: none`), and Thymeleaf configuration.
  - `db/migration/V1__init_schema.sql`: Versioned SQL script creating the `users` table and indexes.
  - `model/User.java` & `repository/UserRepository.java`: User entity and Spring Data JPA repository.
  - `service/UserService.java` & `CustomUserDetailsService.java`: User registration logic with BCrypt encoding and UserDetailsService integration.
  - `config/SecurityConfig.java`: Spring Security configuration permitting public access to login, registration, and static resources.
  - `controller/AuthController.java` & `DashboardController.java`: MVC controllers handling authentication routes and dashboard view.
  - `templates/auth/login.html`, `register.html`, `dashboard/index.html`: AdminLTE 3 Thymeleaf views.
  - Local static assets under `src/main/resources/static/adminlte/` for offline operation.
  - `BUILD_DEPLOY.md`: Build and deployment manual.
- **Decisions made**:
  - Used manual versioned SQL migration scripts (`V1__init_schema.sql`) instead of Hibernate auto DDL to comply with production database governance.
  - Vendored local AdminLTE and Bootstrap assets to ensure compatibility with offline/isolated servers.
- **Notes for Milestone 2**:
  - Database schema and connection are fully operational.
  - Spring Security user context is established. Milestone 2 can now implement `ApiProfile` entity referencing `User`.
- **Deviations from PRD**: None.
