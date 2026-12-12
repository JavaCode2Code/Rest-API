# REST Patient Service

This project provides JAX-RS endpoints for managing patient test data.

## Start the application

```bash
./gradlew bootRun
```

The application is available at:

```text
http://localhost:8080/restws/patientService
```

## Test data

The initial patient is:

```json
{
  "id": 100,
  "name": "Mike"
}
```

Additional patient payload:

```json
{
  "id": 101,
  "name": "Sarah"
}
```

## API examples

### Get all patients

```bash
curl -i http://localhost:8080/restws/patientService/patients
```

### Get a patient by ID

```bash
curl -i http://localhost:8080/restws/patientService/patients/100
```

### Create a patient

```bash
curl -i -X POST \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Sarah\"}" \
  http://localhost:8080/restws/patientService/patients
```

### Update a patient

```bash
curl -i -X PUT \
  -H "Content-Type: application/json" \
  -d "{\"id\":100,\"name\":\"Mike Updated\"}" \
  http://localhost:8080/restws/patientService/patients
```

### Patch a patient

```bash
curl -i -X PATCH \
  -H "Content-Type: application/json" \
  -d "{\"id\":100,\"name\":\"Mike Patched\"}" \
  http://localhost:8080/restws/patientService/patients
```

### Delete a patient

```bash
curl -i -X DELETE \
  http://localhost:8080/restws/patientService/patient/100
```

### HEAD request

```bash
curl -I http://localhost:8080/restws/patientService/patients
```

### OPTIONS request

```bash
curl -i -X OPTIONS \
  http://localhost:8080/restws/patientService/patients
```
