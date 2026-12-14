# REST Web Service Async Test Data

The service processes a list of checks asynchronously.

## Endpoint

```text
POST http://localhost:8080/restwsasync/checkprocessservice/check
Content-Type: application/json
```

## Valid test data

Send this request to receive `true` when the service is running:

```json
{
  "checks": [
    {
      "checkNumber": "CHK-1001",
      "accountNumber": "ACC-001",
      "amount": 125.50
    },
    {
      "checkNumber": "CHK-1002",
      "accountNumber": "ACC-002",
      "amount": 89.25
    }
  ]
}
```

### curl

```bash
curl -X POST "http://localhost:8080/restwsasync/checkprocessservice/check" \
  -H "Content-Type: application/json" \
  -d "{\"checks\":[{\"checkNumber\":\"CHK-1001\",\"accountNumber\":\"ACC-001\",\"amount\":125.50},{\"checkNumber\":\"CHK-1002\",\"accountNumber\":\"ACC-002\",\"amount\":89.25}]}"
```

## Valid XML test data

Send this request with `Content-Type: application/xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<checksList>
  <checks>
    <checkNumber>CHK-1001</checkNumber>
    <accountNumber>ACC-001</accountNumber>
    <amount>125.50</amount>
  </checks>
  <checks>
    <checkNumber>CHK-1002</checkNumber>
    <accountNumber>ACC-002</accountNumber>
    <amount>89.25</amount>
  </checks>
</checksList>
```

### curl

```bash
curl -X POST "http://localhost:8080/restwsasync/checkprocessservice/check" \
  -H "Content-Type: application/xml" \
  --data-binary @- <<'XML'
<?xml version="1.0" encoding="UTF-8"?>
<checksList>
  <checks>
    <checkNumber>CHK-1001</checkNumber>
    <accountNumber>ACC-001</accountNumber>
    <amount>125.50</amount>
  </checks>
  <checks>
    <checkNumber>CHK-1002</checkNumber>
    <accountNumber>ACC-002</accountNumber>
    <amount>89.25</amount>
  </checks>
</checksList>
XML
```

## Invalid XML test data

### Empty check list

```xml
<?xml version="1.0" encoding="UTF-8"?>
<checksList/>
```

### Missing check list

```xml
<?xml version="1.0" encoding="UTF-8"?>
<checksList>
  <checks/>
</checksList>
```

## Invalid test data

These requests exercise the bad-request response.

### Null check list

```json
null
```

### Empty check list

```json
{
  "checks": []
}
```

### Missing check list

```json
{}
```
