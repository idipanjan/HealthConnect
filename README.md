# HealthConnect

HealthConnect is a backend learning project for doctor discovery and appointment booking. The first service, Directory, will own patient and doctor profiles. Use synthetic data for local development.

## Build

Install a Java 21 JDK and ensure your terminal uses it. Run from the repository root.

```powershell
.\mvnw.cmd verify
```

## Run Directory locally

Create a PostgreSQL database named `healthconnect_directory` and a local database user that owns it. Set the credentials in your PowerShell session and start the service.

```powershell
$env:SPRING_DATASOURCE_USERNAME = 'your_local_database_user'
$env:SPRING_DATASOURCE_PASSWORD = Read-Host -MaskInput 'Local database password'
.\mvnw.cmd -pl services/directory spring-boot:run
```

Use `SPRING_DATASOURCE_URL` if the database runs on a different host or port. The service binds to `127.0.0.1:8080` for local exercises. Spring Boot invokes Flyway at startup, and Hibernate validates the schema. The scaffold has zero endpoints and migrations.

## Start tracking with Git

From the repository root, run `git init` and then `git status --short` to review the files before staging.

## First exercise

Add the first Flyway migration under `services/directory/src/main/resources/db/migration/` and implement patient registration in Directory.
