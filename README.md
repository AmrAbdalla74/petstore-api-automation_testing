# PetStore API Automation Framework

REST API test automation framework for the [Swagger PetStore](https://petstore.swagger.io) API,
built with **Java, RestAssured and TestNG**.

## What it covers

| Module | Endpoints tested |
|---|---|
| **User** | create, read, update, delete (+ negative cases) |
| **Pet** | create, read, update, delete, find by status, upload image (+ negative cases) |
| **Store** | create order, read order, delete order, inventory (+ negative cases) |

Each module is tested with:
- **Positive flow**: create → read → update → delete → verify deletion (404)
- **Response body assertions**: values returned match the data sent, not only the status code
- **JSON schema validation**: response structure and field types
- **Negative tests**: non-existing resources return 404

**Current result: 28 tests, 28 passing.**

## Tech stack

- Java 21
- RestAssured 6.2.0
- TestNG 7.12.0
- JSON Schema Validator (RestAssured)
- JavaFaker (random test data)
- Log4j2 (logging)
- Apache POI (Excel data-driven tests)
- Maven

## Project structure

```
src/test/java
├── api.test          # Test classes (userTests, petTests, storeTests, negative tests)
├── endPoint          # Routes + EndPoints (all API calls)
├── pojoPayLoad       # Request/response models (User, Pet, Category, Tag, Order)
└── utilities         # Data factories (Faker), Excel utilities, data providers
src/test/resources
├── schemas           # JSON schema files
├── config / routes   # TODO: name of your properties file
└── pet.jpg           # image used by the upload test
testng.xml            # Test suite
```

## Design

The framework separates three layers per module:

1. **POJO**: the shape of the data sent and received
2. **EndPoints**: one method per API call, URLs read from a properties file
3. **Tests**: scenarios and assertions only

Test data is generated randomly with JavaFaker, so tests don't collide
on the shared public PetStore.

## How to run

**From IntelliJ:** right-click `testng.xml` → Run.

**From the terminal** (TODO: only keep this if Surefire is configured in your `pom.xml`):
```
mvn clean test
```

## Notes and known limitations

- The PetStore API is a **shared public service**: it can be slow, and data created by other
  users may appear in list endpoints (e.g. `findByStatus`).
- The `uploadImage` test sends the file with an explicit MIME type (`image/jpeg`) and
  `Accept: application/json`; otherwise the server returns 500.
- The order `shipDate` is not compared by value, because the server returns it in a different
  format (`+0000`) than the one sent (`Z`).
- Not covered yet: `POST /pet/{petId}` (update with form data), user login/logout.

## Author

Abdo, TODO: add your LinkedIn / GitHub link
