# REST Assured API Automation

A Java-based REST API automation project demonstrating automated API testing using REST Assured, JUnit, Maven, Jackson, and JSONPath.

The project includes examples of request creation, response validation, serialization and deserialization, reusable request models, and API test organization.

## Tech Stack

- Java 17
- REST Assured
- JUnit 4
- Maven
- Jackson
- JSONPath

## Project Structure

```text
src/test/java/
├── deserialization/
├── gorestAPI/
├── requestBuilder/
├── utils/
└── other test examples/
```

## API Testing Examples

The project includes examples of:

- Sending REST API requests
- POST request validation
- DELETE request validation
- HTTP status code validation
- JSON response parsing
- Java object serialization
- JSON response deserialization
- Reusable request data models
- Dynamic test data generation

## Example API Flow

One of the automated scenarios demonstrates a complete API lifecycle:

1. Build user request data
2. Send a POST request to create a user
3. Extract the generated user ID from the response
4. Send a DELETE request for the created user
5. Validate the API response status

## Configuration

Sensitive values such as API tokens should be provided through environment variables rather than hardcoded in the test code.

Example:

```java
String token = System.getenv("GOREST_TOKEN");
```

## Running the Tests

This project supports two clean Maven test modes:

1. Default mode: public-safe tests only, no private credentials required.
2. Authenticated GoRest mode: runs token-dependent tests only when `GOREST_TOKEN` is configured.

Use Java 17 for all runs.

```bash
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 \
PATH=/usr/lib/jvm/java-17-openjdk-amd64/bin:$PATH \
mvn clean test
```

Authenticated GoRest suite (only when `GOREST_TOKEN` is configured):

```bash
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 \
PATH=/usr/lib/jvm/java-17-openjdk-amd64/bin:$PATH \
GOREST_TOKEN=your_token_here mvn -P authenticated-gorest test
```

> Replace `your_token_here` with the actual token value in your environment. Do not commit or hardcode the token in the repository.

## Framework Features

- REST Assured API automation
- Maven dependency management
- JUnit test execution
- Request and response validation
- Jackson serialization
- JSON deserialization
- JSONPath response parsing
- Reusable request models
- Environment-based secret handling

## Future Improvements

Planned improvements include:

- Additional positive and negative API scenarios
- Centralized API configuration
- Reusable request specifications
- Reusable response specifications
- GitHub Actions CI integration
- Improved test reporting
