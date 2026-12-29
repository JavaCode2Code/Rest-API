# Resource Server Test Data

The resource server runs on `http://localhost:8090`. It requires a JWT issued by the authorization server at `http://localhost:8080` and uses the JWKS endpoint:

```text
http://localhost:8080/oauth2/jwks
```

## Prerequisites

1. Start MySQL and create the `productdb` database.
2. Start the authorization server on port `8080`.
3. Start this resource server on port `8090`.
4. Obtain a JWT access token whose `roles` claim contains `USER` or `ADMIN`.

The resource server reads authorities from the JWT `roles` claim. A token used to create coupons must contain `ADMIN` or `ROLE_ADMIN`; retrieving coupons requires `USER`, `ROLE_USER`, `ADMIN`, or `ROLE_ADMIN`.

Example MySQL configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=root
spring.datasource.password=admin
```

## Sample Coupons

| Code | Discount | Expiration Date |
|---|---:|---|
| `SUMMER25` | `25.00` | `2026-12-31` |
| `SAVE10` | `10.00` | `2027-06-30` |
| `WELCOME15` | `15.00` | `2027-01-31` |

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

Users with the `USER` or `ADMIN` role can retrieve a coupon. Coupon codes in the request path must contain uppercase letters only.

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
