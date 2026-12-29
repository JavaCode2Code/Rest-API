# OAuth2 Authorization Server

A Spring Boot authorization server using Spring Security, Spring Authorization Server, Spring Data JPA, and MySQL. User accounts and roles are loaded from the database.

## Requirements

- Java 19
- Maven
- MySQL

## Configuration

The application reads its MySQL connection details from Spring Boot datasource properties. Configure them in `src/main/resources/application.properties` or through environment-specific configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```
The authorization server also requires these application properties:

```properties
keyFile=jwtiscool.jks
password=${JWT_KEYSTORE_PASSWORD}
alias=${JWT_KEY_ALIAS}
providerUrl=http://localhost:8080
```

`keyFile` must name a keystore resource on the application classpath. Set `providerUrl` to the externally reachable issuer URL when deploying outside local development. Keep database and keystore secrets out of source control.

The database must be available and contain the application's user and role data. The project does not include a registration flow or initial user seed data.

## Run

From the project directory:

```shell
mvn spring-boot:run
```

The default issuer is `http://localhost:8080`. The root page (`/`) requires authentication and displays the authorization server name after login. The login form is available at `/login`.

## User passwords

Passwords are checked with BCrypt. Legacy password values that are not BCrypt hashes are converted to BCrypt and saved when that user is loaded for authentication. Existing BCrypt hashes are not changed. New or updated passwords should be BCrypt-encoded before storing them.

## OAuth2

The authorization server configures an in-memory registered client with the authorization-code and refresh-token grants, `read` and `write` scopes, and a redirect URI for the OIDC Debugger. This is development configuration: review and replace the client settings and redirect URI before deploying. In-memory client registrations are reset when the application restarts.

The authorization-code flow has two steps:

1. Start authorization in a browser at `http://localhost:8080/oauth2/authorize?response_type=code&client_id=couponclientapp&scope=read%20write&redirect_uri=https%3A%2F%2Foidcdebugger.com%2Fdebug`. After login and consent, the callback receives a temporary `code`.
2. Exchange that code by sending a form-encoded `POST` request to `http://localhost:8080/oauth2/token`. Include `grant_type=authorization_code`, `client_id`, the configured `client_secret`, the returned `code`, and the same `redirect_uri`. Opening `/oauth2/token` directly in a browser sends `GET` and will not issue a token.

## Build and test

```shell
mvn test
mvn package
```
