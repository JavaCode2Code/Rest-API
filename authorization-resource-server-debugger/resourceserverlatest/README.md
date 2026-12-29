
# Resource Server Test Data

The resource server runs on `http://localhost:8090`. It requires a JWT issued by the authorization server at
`http://localhost:8080` and uses the JWKS endpoint:

```text
http://localhost:8080/oauth2/jwks
```

## Prerequisites

1. Start MySQL and create the `productdb` database.
2. Start the authorization server on port `8080`.
3. Start this resource server on port `8090`.
4. Obtain a JWT access token whose `roles` claim contains `USER` or `ADMIN`.

The resource server reads authorities from the JWT `roles` claim. A token used to create coupons must contain `ADMIN` or
`ROLE_ADMIN`; retrieving coupons requires `USER`, `ROLE_USER`, `ADMIN`, or `ROLE_ADMIN`.

Example MySQL configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=root
spring.datasource.password=admin
```

## Sample Coupons

| Code        | Discount | Expiration Date |
|-------------|---------:|-----------------|
| `SUMMER25`  |  `25.00` | `2026-12-31`    |
| `SAVE10`    |  `10.00` | `2027-06-30`    |
| `WELCOME15` |  `15.00` | `2027-01-31`    |

## Create Coupons

Only an `ADMIN` can create coupons.

### Summer coupon

```powershell
curl.exe -X POST "http://localhost:8090/couponapi/coupons" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"code":"SUMMER25","discount":25.00,"expDate":"2026-12-31"}'
```

### Standard discount coupon

```powershell
curl.exe -X POST "http://localhost:8090/couponapi/coupons" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"code":"SAVE10","discount":10.00,"expDate":"2027-06-30"}'
```

### Welcome coupon

```powershell
curl.exe -X POST "http://localhost:8090/couponapi/coupons" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"code":"WELCOME15","discount":15.00,"expDate":"2027-01-31"}'
```

## Get a Coupon

Users with the `USER` or `ADMIN` role can retrieve a coupon. Coupon codes in the request path must contain uppercase
letters only.

```powershell
curl.exe "http://localhost:8090/couponapi/coupons/SUMMER25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>"
```

Example response:

```json
{
  "id": 1,
  "code": "SUMMER25",
  "discount": 25.00,
  "expDate": "2026-12-31"
}
```

## Optional SQL Test Data

Create the coupon table manually or let JPA create it, then insert test rows:

```sql
CREATE DATABASE IF NOT EXISTS productdb;
USE productdb;

INSERT INTO coupon (code, discount, exp_date)
VALUES
  ('SUMMER25', 25.00, '2026-12-31'),
  ('SAVE10', 10.00, '2027-06-30'),
  ('WELCOME15', 15.00, '2027-01-31');
```

## HTTP Method Test Data

Replace `<ACCESS_TOKEN>` with a valid JWT. Use a new coupon code for POST tests so duplicate records are not created.

| Method | URL | Authorization | Test Data | Expected Result |
|--------|-----|---------------|-----------|-----------------|
| `POST` | `http://localhost:8090/couponapi/coupons` | `ADMIN` or `ROLE_ADMIN` | `{"code":"TEST25","discount":25.00,"expDate":"2027-12-31"}` | Coupon created |
| `GET` | `http://localhost:8090/couponapi/coupons/TEST25` | `USER`, `ROLE_USER`, `ADMIN`, or `ROLE_ADMIN` | No body | Coupon returned |
| `PUT` | `http://localhost:8090/couponapi/coupons/TEST25` | `ADMIN` or `ROLE_ADMIN` | `{"code":"TEST25","discount":20.00,"expDate":"2027-12-31"}` | Full update, if supported |
| `PATCH` | `http://localhost:8090/couponapi/coupons/TEST25` | `ADMIN` or `ROLE_ADMIN` | `{"discount":20.00}` | Partial update, if supported |
| `DELETE` | `http://localhost:8090/couponapi/coupons/TEST25` | `ADMIN` or `ROLE_ADMIN` | No body | Coupon deleted, if supported |
| `HEAD` | `http://localhost:8090/couponapi/coupons/TEST25` | `USER`, `ROLE_USER`, `ADMIN`, or `ROLE_ADMIN` | No body | Headers returned without a response body |
| `OPTIONS` | `http://localhost:8090/couponapi/coupons` | Optional | No body | Allowed HTTP methods returned |

### POST

```powershell
curl.exe -X POST "http://localhost:8090/couponapi/coupons" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"code":"TEST25","discount":25.00,"expDate":"2027-12-31"}'
```

### GET

```powershell
curl.exe "http://localhost:8090/couponapi/coupons/TEST25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>"
```

### PUT

```powershell
curl.exe -X PUT "http://localhost:8090/couponapi/coupons/TEST25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"code":"TEST25","discount":20.00,"expDate":"2027-12-31"}'
```

### PATCH

```powershell
curl.exe -X PATCH "http://localhost:8090/couponapi/coupons/TEST25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -H "Content-Type: application/json" `
  -d '{"discount":20.00}'
```

### DELETE

```powershell
curl.exe -X DELETE "http://localhost:8090/couponapi/coupons/TEST25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>"
```

### HEAD

```powershell
curl.exe -I "http://localhost:8090/couponapi/coupons/TEST25" `
  -H "Authorization: Bearer <ACCESS_TOKEN>"
```

### OPTIONS

```powershell
curl.exe -X OPTIONS "http://localhost:8090/couponapi/coupons" `
  -H "Authorization: Bearer <ACCESS_TOKEN>" `
  -i
```

