# REST Web Services - Patient API

A RESTful patient service built with Spring Boot, Apache CXF JAX-RS, and Gradle. It provides a small in-memory patient and prescription API and supports XML and JSON responses.

## Technology

- Java 21
- Spring Boot 4.2.1
- Apache CXF 4.2.5
- JAX-RS
- Jackson JSON provider
- Gradle

## Requirements

- JDK 21
- No external database is required

## Build and Run

### Windows

```powershell
.\gradlew.bat bootRun
```

### Linux or macOS

```bash
./gradlew bootRun
```

The application listens on `http://localhost:8080` by default.

To build a WAR:

```powershell
.\gradlew.bat clean bootWar
```

The generated WAR is in `build/libs/restws-swagger-api-0.0.1-SNAPSHOT.war`.

To run the test suite:

```powershell
.\gradlew.bat test
```

The tests cover application startup, initial patient data, add/update/delete behavior,
missing-patient responses, and prescription/medicine lookup.

### Test data

Each service test creates a fresh in-memory service instance with this initial data:

| Record | ID | Test value |
|---|---:|---|
| Patient | `123` | `John` |
| Prescription | `223` | `prescription 223` |
| Medicine | `323` | `Medicine 323` |

The add/delete test creates patient `124` named `Bharath`, then deletes it. The update
test changes patient `123` to `John Updated`. Tests for updates and deletes of missing
patients use ID `999` and expect HTTP status `304 Not Modified`.

## Service Endpoints

The CXF configuration exposes the service at:

```text
/services/patientservice
```

Example base URL:

```text
http://localhost:8080/services/patientservice
```

OpenAPI JSON is available at `http://localhost:8080/services/patientservice/openapi.json`.
Swagger UI is available at `http://localhost:8080/services/patientservice/api-docs/?url=/services/patientservice/openapi.json`.

When deployed with a servlet context, such as `/restws`, prefix the paths with that context:

```text
http://localhost:8080/restws/services/patientservice
```

The following operations are available:

| Method | Path | Request body | Description |
|---|---|---|---|
| `GET` | `/patients/{id}/` | None | Get a patient |
| `POST` | `/patients/` | Patient | Add a patient |
| `PUT` | `/patients/` | Patient | Update a patient |
| `DELETE` | `/patients/{id}/` | None | Delete a patient |
| `GET` | `/prescriptions/{id}/` | None | Get a prescription |
| `GET` | `/prescriptions/{prescriptionId}/medicines/{id}/` | None | Get a medicine in a prescription |

The service can produce `application/json` or `application/xml`.

## Examples

Get the initial patient:

```powershell
Invoke-RestMethod "http://localhost:8080/services/patientservice/patients/123/"
```

Get a prescription:

```powershell
Invoke-RestMethod "http://localhost:8080/services/patientservice/prescriptions/223/"
```

Get a prescription medicine:

```powershell
Invoke-RestMethod "http://localhost:8080/services/patientservice/prescriptions/223/medicines/323/"
```

Add a patient as JSON:

```powershell
$patient = @{ name = "Sateesh" } | ConvertTo-Json
Invoke-RestMethod `
  -Uri "http://localhost:8080/services/patientservice/patients/" `
  -Method Post `
  -ContentType "application/json" `
  -Body $patient
```

Update a patient as JSON:

```powershell
$patient = @{ id = 124; name = "Sateesh T" } | ConvertTo-Json
Invoke-RestMethod `
  -Uri "http://localhost:8080/services/patientservice/patients/" `
  -Method Put `
  -ContentType "application/json" `
  -Body $patient
```

Delete a patient:

```powershell
Invoke-RestMethod `
  -Uri "http://localhost:8080/services/patientservice/patients/124/" `
  -Method Delete
```

## Data Models

### Patient

```json
{
  "id": 123,
  "name": "John"
}
```

### Prescription

```json
{
  "id": 223,
  "description": "prescription 223"
}
```

### Medicine

```json
{
  "id": 323,
  "description": "Medicine 323"
}
```

## Initial Data

On startup, the service initializes:

- Patient `123` - `John`
- Prescription `223` - `prescription 223`
- Medicine `323` - `Medicine 323`

Added, updated, and deleted data is held only in memory and is lost when the application restarts.
