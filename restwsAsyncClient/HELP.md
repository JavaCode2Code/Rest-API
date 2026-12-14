# Getting Started

### Reference Documentation

For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/4.2.0/gradle-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.2.0/gradle-plugin/packaging-oci-image.html)

### Additional Links

These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

### Calling the check service

The client requires one or more checks as repeating command-line triples:
`<checkNumber> <accountNumber> <amount>`. For example:

```text
com.scjp.rest.CheckProcessingClient 12345 987654321 25.50
```

Set `CHECK_PROCESSING_SERVICE_URL` or the `check.processing.service-url` system
property to override the default endpoint
`http://localhost:8080/restwsasync/services/checkprocessservice/check`.
