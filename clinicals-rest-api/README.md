# Clinicals REST API

A Spring Boot REST API for managing patients and their clinical data. Apache CXF serves the JAX-RS endpoints.

## Requirements

- Java 21
- MySQL with a database named `clinicals`

Configure the datasource in `src/main/resources/application.properties` for your local MySQL instance before starting the application.

## Run and test

From the project directory, start the application:

```powershell
.\gradlew.bat bootRun
```

The base URL is `http://localhost:8080/clinicalsapi/api`. The following PowerShell flow creates a patient, adds clinical data, then retrieves and analyzes it. Run each request in the same PowerShell session.

```powershell
$baseUrl = "http://localhost:8080/clinicalsapi/api"

# Create a patient; the response includes its generated ID.
$patient = Invoke-RestMethod -Method Post `
  -Uri "$baseUrl/patients" `
  -ContentType "application/json" `
  -Body '{"firstName":"Sam","lastName":"Taylor","age":35}'
$patientId = $patient.id

# Add clinical data for that patient.
Invoke-RestMethod -Method Post `
  -Uri "$baseUrl/clinicals" `
  -ContentType "application/json" `
  -Body (@{
    patientId = $patientId
    componentName = "hw"
    componentValue = "70/180"
  } | ConvertTo-Json)

# List clinical data and request the patient analysis.
Invoke-RestMethod -Method Get -Uri "$baseUrl/clinicals"
Invoke-RestMethod -Method Get -Uri "$baseUrl/patients/analyze/$patientId"
```

The `hw` value format is `height-in-inches/weight-in-pounds`. For the sample `70/180`, the analyze response includes a BMI clinical-data entry with a value of approximately `25.83 kg/m²`.

| Component name | Component value | Expected BMI |
|---|---:|---:|
| `hw` | `70/180` (70 in, 180 lb) | `25.83 kg/m²` |
| `hw` | `72/200` (72 in, 200 lb) | `27.12 kg/m²` |

BMI is calculated as weight in kilograms divided by height in meters squared. To inspect the calculated entry from the flow above:

```powershell
$analysis = Invoke-RestMethod -Method Get -Uri "$baseUrl/patients/analyze/$patientId"
$analysis.clinicalDataList | Where-Object componentName -eq "bmi"
```

## Endpoints

All endpoints consume and produce JSON unless noted.

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/patients` | List patients |
| `POST` | `/patients` | Create a patient; the ID is generated |
| `GET` | `/patients/{id}` | Get a patient |
| `PUT` | `/patients/{id}` | Update a patient's name and age |
| `DELETE` | `/patients/{id}` | Delete a patient |
| `GET` | `/patients/analyze/{id}` | Return a patient with calculated BMI clinical data |
| `GET` | `/clinicals` | List clinical data |
| `POST` | `/clinicals` | Add clinical data to an existing patient |

Example clinical-data request:

```json
{
  "patientId": 1,
  "componentName": "hw",
  "componentValue": "70/180"
}
```

## Run tests

```powershell
.\gradlew.bat test
```
