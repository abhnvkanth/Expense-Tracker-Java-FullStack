# Project Audit and Test Report

**Audit date:** 12 November 2026  
**Status:** Partially prepared; not cleared for a live database-backed demonstration until Java 17, Maven, and MySQL are available and the application is started successfully.

## Audit

The repository contains a Spring Boot 3.5.4 / Java 17 Maven application with MVC controllers, JPA entities/repositories, services, Thymeleaf templates, Spring Security, and PDF/Excel libraries. Implemented paths include registration/login, dashboard, expense creation/listing, categories, reports, exports, and profile. The source tree has no static resource directory. The `bin/` folder contains apparent stale compiled/source artifacts and is not part of the Maven source layout.

Important findings:

- `application.properties` originally contained a literal MySQL password and `ddl-auto=create`, which could erase stored data at startup. Configuration now reads credentials from environment variables and uses `update`.
- Security uses BCrypt; user lookups are email-based and expense queries used by the main pages are scoped to the signed-in user. CSRF is enabled by Spring Security defaults.
- Registration had no duplicate-email or password-length validation, and trusted a user-entered account creation date. Server-side checks now reject duplicate/invalid email and short passwords, and set creation date on the server. Email is unique in the entity mapping.
- The dashboard linked to `/dashboard` although its route is `/home`, and contained a second chart initializer targeting a nonexistent canvas. Both were corrected. The dashboard transaction count now queries the current month.
- Report category-chart data was populated from daily series. Report chart data now uses the category aggregation.
- Report exports previously relied on an incompatible `@AuthenticationPrincipal User` cast. They now resolve the database user from the authenticated principal. Excel MIME type was corrected; PDF generation errors now propagate instead of being silently printed.
- Navigation includes a POST logout form, matching Spring Security's session-terminating logout endpoint. A GET route that only redirected without ending the session was removed.
- The Vercel mention in the old README had no supporting deployment configuration. No Vercel build/deployment configuration was found.

## Changes made

- Replaced hardcoded database connection details and destructive schema recreation with environment-based settings and `ddl-auto=update`.
- Aligned MySQL Connector/J with the current Maven coordinates and removed the mismatched Boot Maven plugin version override.
- Added missing-user handling in authentication and server-side registration validation.
- Fixed dashboard link, duplicate chart initialization, monthly transaction count, logout flow, report chart source, and export user resolution/content type.
- Rewrote README with actual source-backed feature claims, setup commands, architecture, limitations, screenshots location, and deployment note.

## Verification performed

- Inspected the Maven dependency list, main source tree, templates, application properties, README, test source, and deployment-related files.
- `java -version`: PATH provides Java 27.0.1; `JAVA_HOME` points to JDK 23. The project targets Java 17 bytecode. A Java 17 runtime was not available for verification.
- `mvn -version`: Maven is not directly on PATH. Fixed `mvnw.cmd` to quote its Maven executable path, which allowed the wrapper to start.
- `mvnw.cmd clean test`: Maven started after the wrapper fix but failed in the clean phase while removing the existing `target` directory.
- `mvnw.cmd test`: resources copied and Maven attempted to compile 20 main source files, but javac failed while accessing the cached Spring Boot logging starter JAR in the user Maven repository. Test execution was not reached.
- `mvnw.cmd package`: main sources were treated as up to date; test compilation failed with the same cached JAR access error. No package was produced.
- No MySQL connection, browser flow, export download, or restart persistence check was executed. No pass is claimed for these.

## Features not verified / known limitations

- Registration, duplicate handling, valid/invalid login, password persistence, logout, authorization, isolation between two users, and data persistence need live verification.
- Dashboard amounts, categories, recent transaction presentation, and date filters need test data and database verification. The latest transaction row is shown, not a multi-row recent list.
- Editing, deletion, and pagination are not implemented.
- Report granularity selector does not change aggregation; exports currently cover all expenses for the logged-in user rather than active filters.
- Date/amount validation relies substantially on HTML controls; robust server-side transaction validation is still needed.
- Browser rendering and external CDN assets were not checked.
- The checked-in integration smoke test requires a reachable configured MySQL server. No test profile with isolated database is provided.

## Database configuration and startup

The app expects MySQL at `localhost:3306`, database `expensetracker`, username `root` by default. Set `DB_USERNAME` and `DB_PASSWORD` in the process environment; optionally set `DB_URL`. Create the database with `CREATE DATABASE expensetracker;` if automatic creation is unavailable. Tables are updated without dropping existing records.

On Windows, start MySQL from Services (service name depends on installation), or run the MySQL 8 server executable using the installation's configured data directory. Then configure credentials in PowerShell and run:

```powershell
$env:DB_USERNAME = 'root'
$env:DB_PASSWORD = 'your-local-mysql-password'
.\mvnw.cmd spring-boot:run
```

If Maven cannot initialize its local repository, point Maven to a writable local cache. The application URL after successful startup is `http://localhost:8080`.

## Presentation run-through

1. Register a demo account and show the duplicate-email rejection.
2. Log in and show the dashboard's current-month summary and category chart.
3. Add a dated transaction, then show it in the transaction list and category summary.
4. Open reports, apply a date/category/amount filter, and show the charts/top categories.
5. Download the PDF and Excel reports and open the profile page.
6. Log out and demonstrate that protected pages return to login.

Run this sequence only after the project compiles and MySQL connectivity is confirmed. Seed a few known amounts/dates beforehand to make calculations easy to explain.
