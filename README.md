# REST Assured API Automation

[![API Automation Tests](https://github.com/efarziyev/rest-assured-api-automation/actions/workflows/main.yml/badge.svg)](https://github.com/efarziyev/rest-assured-api-automation/actions/workflows/main.yml)

A Java-based REST API automation project demonstrating automated API testing using REST Assured, JUnit, Maven, Jackson, and JSONPath.

The project includes examples of request creation, response validation, serialization and deserialization, reusable request models, and API test organization.

## Tech Stack

- Java 17
- REST Assured
- JUnit 4
- Maven
- Jackson
- JSONPath
- GitHub Actions

## Project Structure

```text
src/test/java/
├── deserialization/
├── dummyjson/
├── gorestAPI/
├── requestBuilder/
└── utils/
```

## API Testing Examples

The project includes examples of:

- GET, POST, PUT, and DELETE API requests
- HTTP status code validation
- Request and response validation
- JSON response parsing
- Java object serialization
- JSON response deserialization
- Reusable request builders
- Dynamic test data generation
- Public and authenticated API test scenarios

## Example API Flow

One of the automated scenarios demonstrates a complete API lifecycle:

1. Build user request data
2. Send a POST request to create a user
3. Extract the generated user ID from the response
4. Send a DELETE request for the created user
5. Validate the API response status

## Configuration

Sensitive values such as API tokens are provided through environment variables rather than hardcoded in the test code.

Example:

```java
String token = System.getenv("GOREST_TOKEN");
```

## Running the Tests

The project supports two Maven test modes.

### Default Test Suite

Runs public-safe tests that do not require private credentials.

Use Java 17:

```bash
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 \
PATH=/usr/lib/jvm/java-17-openjdk-amd64/bin:$PATH \
mvn clean test
```

### Authenticated GoRest Suite

Token-dependent GoRest tests can be executed when the `GOREST_TOKEN` environment variable is configured.

```bash
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 \
PATH=/usr/lib/jvm/java-17-openjdk-amd64/bin:$PATH \
GOREST_TOKEN=your_token_here \
mvn -P authenticated-gorest test
```

> Replace `your_token_here` with the actual token value in your local environment. Never commit or hardcode API tokens in the repository.

## Continuous Integration

GitHub Actions is configured to automatically execute the public-safe API automation suite.

The CI pipeline runs on:

- Pushes to the `main` branch
- Pull requests targeting the `main` branch

The pipeline:

1. Checks out the repository
2. Sets up Java 17
3. Caches Maven dependencies
4. Executes `mvn clean test`
5. Reports the test result through GitHub Actions

The build status is displayed at the top of this README.

## Framework Features

- REST Assured API automation
- Maven dependency management
- JUnit test execution
- GET, POST, PUT, and DELETE coverage
- Request and response validation
- Jackson serialization and deserialization
- JSONPath response parsing
- Reusable request builders
- Reusable utility methods
- Environment-based secret handling
- Public and authenticated test separation
- GitHub Actions CI pipeline

## Future Improvements

Planned improvements include:

- Additional positive and negative API scenarios
- Reusable request specifications
- Reusable response specifications
- Enhanced test reporting
- Test data management improvements
