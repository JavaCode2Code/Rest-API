# TutorApp Course REST API

The API is available at `http://localhost:8080/api/courses`.

## Course fields

| Field | Type | Example |
|---|---|---|
| `id` | Long | `1` |
| `name` | String | `Java Programming` |
| `taughtBy` | String | `Dr. Smith` |
| `price` | BigDecimal | `299.99` |
| `rating` | Double | `4.8` |

## Test data

Use these requests to create sample courses.

### Create a Java course

```http
POST /api/courses
Content-Type: application/json

{
  "name": "Java Programming",
  "taughtBy": "Dr. Smith",
  "price": 299.99,
  "rating": 4.8
}
```

### Create a Spring Boot course

```http
POST /api/courses
Content-Type: application/json

{
  "name": "Spring Boot and REST APIs",
  "taughtBy": "Jane Wilson",
  "price": 349.50,
  "rating": 4.9
}
```

### Create a database course

```http
POST /api/courses
Content-Type: application/json

{
  "name": "SQL and Database Design",
  "taughtBy": "Michael Brown",
  "price": 199.00,
  "rating": 4.6
}
```

## cURL examples

```powershell
curl.exe -X POST http://localhost:8080/api/courses `
  -H "Content-Type: application/json" `
  -d '{"name":"Java Programming","taughtBy":"Dr. Smith","price":299.99,"rating":4.8}'

curl.exe -X POST http://localhost:8080/api/courses `
  -H "Content-Type: application/json" `
  -d '{"name":"Spring Boot and REST APIs","taughtBy":"Jane Wilson","price":349.50,"rating":4.9}'

curl.exe http://localhost:8080/api/courses
curl.exe http://localhost:8080/api/courses/1
```

## Update test

```powershell
curl.exe -X PUT http://localhost:8080/api/courses/1 `
  -H "Content-Type: application/json" `
  -d '{"name":"Advanced Java Programming","taughtBy":"Dr. Smith","price":399.99,"rating":4.9}'
```

## Delete test

```powershell
curl.exe -X DELETE http://localhost:8080/api/courses/1
```

