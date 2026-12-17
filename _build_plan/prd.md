# API Tester

> **About these build-plan files:** Everything in `_build_plan/` (this PRD and the per-milestone folders) is a **temporary documentation and guidance artifact** for the initial build-out of this codebase. These files are not functional — no code, configuration, runtime logic, tests, or deployment process should import, read, reference, or depend on anything in `_build_plan/`. Once the initial milestones are built and shipped, the entire `_build_plan/` folder is expected to be deleted from the codebase. Do not treat it as long-living documentation.

## What we're building

An API Tester web application that lets users save API profiles with endpoint URLs, HTTP methods, and JSON request templates. Selecting a profile dynamically generates an input form for JSON keys, allowing users to send test requests and view HTTP responses. The application is built using Spring Boot 2, Thymeleaf with AdminLTE layout, Spring Security, Spring Data JPA, and PostgreSQL on localhost:5432, designed to run on Apache Tomcat 9. The build is structured across four clear milestones.

---

### What the app does

- **User Authentication**: Secure registration, login, and session management powered by Spring Security and AdminLTE.
- **API Profile Management**: Create, list, edit, and delete reusable API profiles containing endpoint URLs, HTTP methods, headers, and JSON templates.
- **Dynamic JSON Form Generator**: Automatically parses JSON request templates into interactive form inputs for easy value entry.
- **API Execution & Response Viewer**: Executes HTTP requests and displays status codes, response times, headers, and formatted JSON bodies.
- **Request History Logs**: Tracks past test executions with timestamps, request payloads, and response inspection.
- **Build & Deployment Documentation**: Comprehensive guides for configuring PostgreSQL, building via Maven, and deploying on Tomcat 9.

---

### Already provided by the environment

- Java & SDKMAN runtime
- Maven build tool
- Apache Tomcat 9 server
- PostgreSQL database server (localhost:5432)

---

### Out of scope (v1)

- **OAuth2 / SSO Login** — Third-party logins (Google/GitHub) are deferred to v2.
- **Team Profile Sharing** — v1 profiles are private per user account.
- **Automated Cron Testing** — Scheduled or CI/CD test execution is reserved for v2.
- **Postman / OpenAPI Import** — Manual profile creation for v1.
- **GraphQL & gRPC** — REST JSON APIs only for v1.

---

### Data model

#### User
- `id` — Unique identifier for the user account
- `username` — Unique login username
- `password` — Secure hashed password

**Related to** · ApiProfile, ApiHistory

#### ApiProfile
- `id` — Unique profile identifier
- `name` — Descriptive name of the API profile
- `url` — Target endpoint URL
- `httpMethod` — HTTP method (GET, POST, PUT, DELETE)
- `headers` — Request headers (JSON format)
- `jsonTemplate` — JSON request body structure template

**Related to** · User, ApiHistory

#### ApiHistory
- `id` — Unique execution log identifier
- `profileName / url / method` — Snapshot of executed profile details
- `requestPayloads` — Headers and body sent during test
- `responseStatus & time` — HTTP status code and duration in milliseconds
- `responsePayloads` — Response headers and body received
- `executedAt` — Timestamp of execution

**Related to** · User, ApiProfile

---

## Milestone 1 — Foundation, Auth, AdminLTE Layout & Initial Docs

Sets up the Spring Boot project structure, PostgreSQL database connection, Spring Security authentication, AdminLTE dashboard layout, and foundational build & deployment documentation.

### What gets built
- Spring Boot 2 Maven project structure with Lombok, JPA, and PostgreSQL configuration
- Spring Security user authentication (login/register) and database User entity
- AdminLTE dashboard layout integrated into Thymeleaf templates
- Initial build and deployment documentation (Maven & Tomcat 9 instructions)

### What milestone 1 explicitly does NOT include
- API profile management CRUD
- Dynamic JSON form generator and execution engine
- Request history logs

### Done when
User can register, log in, view the AdminLTE dashboard layout, and read the setup/build documentation.

---

## Milestone 2 — API Profile Management

Implements the database entity, repository, service, and Thymeleaf views for managing reusable API profiles (URL, method, headers, JSON template).

### What gets built
- ApiProfile database entity and repository tied to User
- Profile list view with search and pagination
- Create and Edit profile forms (name, URL, HTTP method dropdown, headers, JSON template editor)
- Delete profile action with confirmation

### What milestone 2 explicitly does NOT include
- Dynamic JSON form generation and API execution
- Request history logs

### Done when
Users can create, view, edit, and delete API profiles with endpoints, methods, and JSON templates within the AdminLTE UI.

---

## Milestone 3 — Dynamic JSON Form Generator & HTTP Execution Engine

Builds the test runner screen: parsing profile JSON templates into dynamic input forms, sending requests via backend HTTP client, and displaying responses.

### What gets built
- Profile test view that parses JSON templates into dynamic form fields
- Backend HTTP request execution service (RestTemplate / WebClient) supporting GET, POST, PUT, DELETE
- Response Viewer showing HTTP status, response time in ms, response headers, and formatted JSON body

### What milestone 3 explicitly does NOT include
- Persistent request execution history logs

### Done when
Selecting an API profile generates form inputs from its JSON template, and clicking Send successfully hits the endpoint and displays status, time, headers, and response body.

---

## Milestone 4 — Request History, Documentation Updates & v2 Roadmap

Adds request execution logging, history viewer, finalizes comprehensive build & deployment documentation updates, and outlines the v2 roadmap.

### What gets built
- ApiHistory database entity and automatic logging of every executed request
- History list view and detail inspector for past test runs
- Updated documentation for build, packaging, and Tomcat 9 deployment
- v2 Roadmap documentation (OAuth2, Team sharing, Postman import, GraphQL)

### What milestone 4 explicitly does NOT include
- Automated test scheduling (v2)

### Done when
Executed API calls automatically record to history, users can view past logs, and complete build/deployment documentation is available.
