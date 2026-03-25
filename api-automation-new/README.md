# Federation API Automation Framework

## 1. Project Structure & Creation

The first step is to create a clean, modular Maven project structure. This ensures:
- **Separation of concerns** (API clients, business logic, config, tests)
- **Scalability** for new APIs, environments, and test types
- **CI/CD and reporting readiness**

**Recommended structure:**
```
api-automation-new/
├── pom.xml
├── Jenkinsfile
├── README.md
├── src/
│   ├── main/java/
│   │   ├── adapter/       # HTTP clients (see below)
│   │   ├── dao/          # Data Access Layer (NEW)
│   │   ├── model/        # POJOs for request/response
│   │   ├── service/      # Business logic layer
│   │   ├── controller/   # Orchestration layer
│   │   ├── config/       # Config loader
│   │   └── utils/        # Logger, Retry, Allure, JSON diff, schema
│   ├── main/resources/config/
│   │   ├── config.properties
│   │   └── logback.xml
│   └── test/java/
│       ├── FederationFunctionalTests.java
│       ├── FederationNegativeTests.java
│       ├── FederationBusinessLogicTests.java
│       ├── FederationPerformanceTests.java
│       ├── FederationEdgeCaseTests.java
│       ├── FederationRetryTests.java
│       └── FederationDownstreamTests.java
│   └── test/resources/
│       ├── testdata/federationData.json
│       └── testng.xml
```

---

## 2. Adapter Class (HTTP Client)

### **Why create an Adapter class?**
- **Centralizes all HTTP calls**: All HTTP requests to Federation/Optimus APIs are made through a single, reusable class.
- **Abstracts Rest Assured**: Business logic never directly uses Rest Assured; instead, it calls methods on the adapter. This:
  - Makes code cleaner and more readable
  - Allows you to change the HTTP client (e.g., to WebClient) with minimal refactoring
- **Thread safety**: Each adapter instance uses a thread-safe `RequestSpecification`.
- **Config-driven**: All URLs, headers, and API keys are loaded from config, not hardcoded.
- **Pure technical layer**: Handles only HTTP implementation details, no business logic.
- **Best practice**: In enterprise frameworks, adapters decouple business logic from HTTP details, enable mocking, and support multi-environment testing.

### **How is it implemented?**
- Uses **Rest Assured** for HTTP requests
- Builds a `RequestSpecification` with all headers and base URL from config
- Provides methods like `postProfile(Object body)` for Federation API, and `getByRtn(String rtn)` for Optimus
- Can be extended for custom error handling, logging, or retry logic

### **Sample Adapter (FederationApiAdapter.java)**
```java
package adapter;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class FederationApiAdapter {
    private final RequestSpecification spec;

    public FederationApiAdapter() {
        ConfigManager cfg = ConfigManager.getInstance();
        spec = new RequestSpecBuilder()
            .setBaseUri(cfg.get("federation.baseUrl"))
            .addHeader("Content-Type", "application/json")
            .addHeader("source", cfg.get("federation.source"))
            .addHeader("clientName", cfg.get("federation.clientName"))
            .addHeader("version", cfg.get("federation.version"))
            .addHeader("api-key", cfg.get("federation.apiKey"))
            .build();
    }

    public Response postProfile(Object body) {
        return given().spec(spec).body(body).post("/federation/user/profile");
    }
}
```

---

## 3. DAO Layer (Data Access Layer) - NEW

### **Why create a DAO layer?**
- **Enterprise-level separation**: Separates business logic from HTTP implementation
- **Testability**: Easy to mock DAO layer for unit testing
- **Maintainability**: Changes to HTTP client don't affect business logic
- **Reusability**: DAO methods can be reused across different services
- **Validation**: Centralizes business validation logic
- **Error Handling**: Centralized error handling and response mapping

### **How is it implemented?**
- Contains business logic for data operations
- Handles validation, transformation, and error handling
- Maps between domain objects and API responses
- Uses adapters for actual HTTP calls
- Provides clean, domain-specific methods

### **Sample DAO (FederationDAO.java)**
```java
package dao;

import adapter.FederationApiAdapter;
import model.FederationRequest;
import model.FederationResponse;
import utils.ResponseMapper;

public class FederationDAO {
    private final FederationApiAdapter adapter;
    private final ResponseMapper responseMapper;

    public FederationDAO() {
        this.adapter = new FederationApiAdapter();
        this.responseMapper = new ResponseMapper();
    }

    public FederationResponse createUserProfile(FederationRequest request) {
        // Business logic for profile creation
        validateRequest(request);
        
        // Make the API call
        Response response = adapter.postProfile(request);
        
        // Handle response and map to domain object
        return responseMapper.mapToFederationResponse(response);
    }

    private void validateRequest(FederationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        // Add more validation logic as needed
    }
}
```

---

## 4. POJOs (Model Classes)
**What:**  
Java classes (with Lombok) that represent the structure of API requests and responses.

**Why:**  
They provide type safety, make assertions easy, and allow for automatic JSON serialization/deserialization with Jackson.

**Available POJOs:**
- `FederationRequest`: Request structure for Federation API calls
- `FederationResponse`: Response structure from Federation API calls
- `ApiResponse<T>`: Generic response wrapper for all API calls
- `ErrorResponse`: Error response structure
- `UserProfile`: User profile information
- `TestData`: Test data for data-driven testing

**How:**  
Each field maps to a JSON property. Nested classes represent nested JSON objects/arrays.

**Example:**
```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FederationRequest {
    private List<PrimaryId> primaryIds;
    private String source;
    private String clientName;
    private String version;
    private Map<String, Object> metadata;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PrimaryId {
        private String id;
        private String type;
        private Map<String, Object> customAttributes;
        private String status;
        private String createdDate;
        private String updatedDate;
    }
}
```

**Usage:**
```java
FederationRequest request = FederationRequest.builder()
    .primaryIds(Arrays.asList(
        FederationRequest.PrimaryId.builder()
            .id("user123")
            .type("MSISDN")
            .customAttributes(Map.of("key", "value"))
            .build()
    ))
    .source("TEST")
    .clientName("FederationClient")
    .version("1.0")
    .build();
```

**See:** `POJOs.md` for complete documentation of all POJO classes.

---

## 4. Service & Controller

### Service Class
**What:**  
Encapsulates business logic and orchestrates calls to DAO layer.

**Why:**  
Keeps test code clean and focused on validation, not HTTP details. Centralizes business rules, fallback logic, and workflow orchestration.

**How:**  
Calls DAO methods, processes responses, and can implement retry/fallback.

**Example:**
```java
public class FederationService {
    private final FederationDAO federationDAO = new FederationDAO();

    public FederationResponse createUserProfile(FederationRequest request) {
        return federationDAO.createUserProfile(request);
    }

    public FederationResponse updateUserProfile(String userId, FederationRequest request) {
        return federationDAO.updateUserProfile(userId, request);
    }
}
```

### Controller Class
**What:**  
Handles input mapping, orchestration, and test setup.

**Why:**  
Useful for complex flows, chaining multiple service calls, or mapping test data to service calls.

**How:**  
Receives test data, invokes service methods, and returns results for assertions.

**Example:**
```java
public class FederationController {
    private final FederationService service = new FederationService();
    public Response handleFederationRequest(FederationRequest req) {
        return service.sendFederationRequest(req);
    }
}
```

---

## 5. Architecture Flow

### **Enterprise-Level Architecture**
```
Controller → Service → DAO → Adapter → HTTP Client
```

### **Layer Responsibilities:**

1. **Controller** (`FederationController.java`)
   - Handles orchestration and input mapping
   - Entry point for test scenarios
   - Coordinates multiple service calls if needed

2. **Service** (`FederationService.java`)
   - Contains business logic and workflow
   - Coordinates between different DAOs if needed
   - Handles complex business scenarios

3. **DAO** (`FederationDAO.java`) ⭐ **NEW LAYER**
   - Contains data access business logic
   - Handles validation, transformation, and error handling
   - Maps between domain objects and API responses
   - Provides clean, domain-specific methods

4. **Adapter** (`FederationApiAdapter.java`)
   - Handles HTTP client configuration
   - Makes raw API calls
   - Pure technical implementation

5. **Utils** (`ResponseMapper.java`)
   - Handles response mapping and parsing
   - Separates JSON parsing logic

### **Benefits of This Architecture:**
✅ **Separation of Concerns**: Each layer has a single responsibility  
✅ **Testability**: Easy to mock DAO layer for unit testing  
✅ **Maintainability**: Changes to HTTP client don't affect business logic  
✅ **Reusability**: DAO methods can be reused across different services  
✅ **Enterprise Standards**: Follows established patterns  
✅ **Error Handling**: Centralized in DAO layer  
✅ **Validation**: Business validation in DAO layer  

---

## 6. Utilities

**What:**  
Helper classes for logging, retry logic, Allure reporting, JSON diff, and schema validation.

**Why:**  
DRY (Don’t Repeat Yourself): Centralizes common logic. Makes tests more robust, maintainable, and informative.

**How:**  
- LoggerUtil: SLF4J logger for all classes.
- RetryAnalyzer: TestNG retry logic for flaky tests or downstream 5xx.
- AllureUtil: Step and attachment logging for Allure reports.
- JsonDiffUtil: Compares JSON responses for deep equality.
- SchemaValidator: Validates JSON responses against a schema (can use everit-org/json-schema).

### LoggerUtil
**Purpose:** Centralizes logger creation for all classes using SLF4J.
```java
public class LoggerUtil {
    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }
}
```

### RetryAnalyzer
**Purpose:** Retries failed TestNG tests (e.g., for flaky downstream or 5xx errors).
```java
public class RetryAnalyzer implements IRetryAnalyzer {
    private int count = 0, maxTry = 2;
    public boolean retry(ITestResult result) {
        if (count < maxTry) { count++; return true; }
        return false;
    }
}
```

### AllureUtil
**Purpose:** Adds custom steps and attachments to Allure reports for better traceability.
```java
public class AllureUtil {
    public static void logStep(String message) {
        Allure.step(message);
    }
    public static void attach(String name, String content) {
        Allure.addAttachment(name, content);
    }
}
```

### JsonDiffUtil
**Purpose:** Compares two JSON strings for deep equality using Jackson.
```java
public class JsonDiffUtil {
    public static boolean areEqual(String json1, String json2) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode tree1 = mapper.readTree(json1);
        JsonNode tree2 = mapper.readTree(json2);
        return tree1.equals(tree2);
    }
}
```

### SchemaValidator
**Purpose:** Validates a JSON response against a JSON schema (add everit-org/json-schema to pom.xml).
```java
public class SchemaValidator {
    public static void validate(String json, String schemaStr) {
        JSONObject rawSchema = new JSONObject(new JSONTokener(schemaStr));
        Schema schema = SchemaLoader.load(rawSchema);
        schema.validate(new JSONObject(json));
    }
}
```

---

## 6. Test Classes

**What:**  
TestNG classes organized by test category (functional, negative, business logic, performance, edge, retry, downstream).

**Why:**  
Keeps tests modular, maintainable, and easy to expand. Each class focuses on a specific aspect of API quality.

**How:**  
- Use DataProvider for data-driven tests.
- Use Allure steps and attachments for reporting.
- Assert on status codes, response bodies, schema, and business rules.

### Functional Tests
**Purpose:** Validate core API flows (SI only, RTN only, SI+RTN, merge logic, duplicates, etc.)
```java
@Test(dataProvider = "functionalData")
public void testSiOnlyRequest(FederationRequest req) {
    Allure.step("SI only request → validate federation merge");
    Response resp = service.sendFederationRequest(req);
    Assert.assertEquals(resp.getStatusCode(), 200);
}
```

### Negative/Timeout Tests
**Purpose:** Validate error handling (invalid SI, wrong API key, missing headers, timeouts, etc.)
```java
@Test(dataProvider = "negativeData")
public void testInvalidSiType(FederationRequest req) {
    Allure.step("SI type invalid → expect 400 validation");
    Response resp = service.sendFederationRequest(req);
    Assert.assertEquals(resp.getStatusCode(), 400);
}
```

### Business Logic Tests
**Purpose:** Validate business rules (promotion flow, client/source rules, header propagation, fallback, etc.)
```java
@Test(dataProvider = "businessLogicData")
public void testPromotionFlow(FederationRequest req) {
    Allure.step("Business logic: promotion flow");
    Response resp = service.sendFederationRequest(req);
    Assert.assertEquals(resp.getStatusCode(), 200);
}
```

### Performance Tests
**Purpose:** Validate response time, load, and SLA compliance.
```java
@Test(dataProvider = "performanceData")
public void testResponseTimeUnder1Sec(FederationRequest req) {
    Allure.step("Performance: Response time < 1 sec");
    long start = System.currentTimeMillis();
    Response resp = service.sendFederationRequest(req);
    long duration = System.currentTimeMillis() - start;
    Assert.assertTrue(duration < 1000);
}
```

### Edge Case Tests
**Purpose:** Validate handling of empty IDs, special chars, duplicates, staleness, etc.
```java
@Test(dataProvider = "edgeCaseData")
public void testEmptyIds(FederationRequest req) {
    Allure.step("Edge case: Empty IDs");
    Response resp = service.sendFederationRequest(req);
    Assert.assertEquals(resp.getStatusCode(), 400);
}
```

### Retry Logic Tests
**Purpose:** Validate retry on downstream 5xx and exponential backoff.
```java
@Test(dataProvider = "retryData", retryAnalyzer = RetryAnalyzer.class)
public void testRetryOnDownstream5xx(FederationRequest req) {
    Allure.step("Retry logic: Retry on downstream 5xx responses");
    Response resp = service.sendFederationRequest(req);
    Assert.assertTrue(resp.getStatusCode() == 200 || (resp.getStatusCode() >= 500 && resp.getStatusCode() < 600));
}
```

### Downstream/Optimus Tests
**Purpose:** Validate integration with downstream Optimus RTN/SI, fallback, partial data, header propagation, token expiry.
```java
@Test(dataProvider = "downstreamData")
public void testOptimusRtn(FederationRequest req) {
    Allure.step("Downstream: Optimus RTN");
    Response resp = service.sendFederationRequest(req);
    Assert.assertEquals(resp.getStatusCode(), 200);
}
```

---

## 7. Config, Allure, CI/CD, Advanced Usage
- All config in `config.properties` (multi-env)
- Allure reporting via Maven and Jenkins
- Jenkinsfile for CI/CD pipeline
- Advanced usage: custom DataProviders, schema validation, parallelism, etc.

---

## 8. Everything Else
- Troubleshooting, FAQ, onboarding checklist, code style, contribution guidelines, API docs, changelog, release process

---

## Usage

### Local
```sh
mvn clean test -pl api-automation-new -Denv=qa
```

### CI/CD (Jenkins)
- Pipeline auto-generates Allure report and supports env switching:
  - `ENV=qa` (default), can be set in Jenkins params

### Allure Report
```sh
mvn allure:report -pl api-automation-new
open api-automation-new/target/allure-report/index.html
```

---

## Adding/Modifying Tests
- Add new test methods in `src/test/java/`
- Add/modify test data in `src/test/resources/testdata/federationData.json`
- Add new environments in `config.properties`

## Parallelism
- Configured for parallel test execution via Surefire/TestNG

## Contact
- SDET/QA Team 

---

## 10. Sample Test Data

Example entry from `src/test/resources/testdata/federationData.json`:
```json
[
  {
    "primaryIds": [
      { "id": "919205320802", "type": "SI", "customAttributes": { "key": "ck_gender" } },
      { "id": "9818550436", "type": "RTN" }
    ]
  },
  {
    "primaryIds": [
      { "id": "INVALID_SI", "type": "SI" }
    ]
  }
]
```

---

## 11. Troubleshooting
- **Test fails with 401/403:** Check API key, headers, and environment config.
- **Test fails with 400:** Check for missing/invalid fields in payload or headers.
- **Schema validation errors:** Ensure your schema file matches the latest API contract.
- **Timeouts/5xx:** Check downstream service health or simulate with mock/stub.
- **Allure report not generated:** Ensure `allure-maven` plugin is present and results are in the correct directory.
- **Parallel test issues:** Ensure your APIs and test data are thread-safe.

---

## 12. FAQ
**Q: How do I add a new environment?**
A: Add a new block in `config.properties` and use `-Denv=yourenv`.

**Q: How do I add a new test scenario?**
A: Add a new method in the relevant test class and, if needed, add data to `federationData.json`.

**Q: How do I run only one test class?**
A: Use `-Dtest=ClassName` with Maven Surefire.

**Q: How do I generate and view the Allure report?**
A:
```sh
mvn allure:report -pl api-automation-new
open api-automation-new/target/allure-report/index.html
```

**Q: How do I simulate a downstream failure?**
A: Use a mock/stub or temporarily change the downstream URL in config.

---

## 13. Onboarding Checklist
- [ ] Clone the repo and run `mvn clean install`.
- [ ] Set up your environment in `config.properties`.
- [ ] Add/verify your API keys and endpoints.
- [ ] Review and update test data in `federationData.json`.
- [ ] Run tests locally: `mvn test -pl api-automation-new -Denv=qa`
- [ ] Generate and review Allure report.
- [ ] Integrate with Jenkins or your CI/CD system.
- [ ] Add new test cases as needed.
- [ ] Review README for advanced usage and troubleshooting.

---

## 14. Code Style Guide
- Follow [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
- Use 4 spaces for indentation
- Use meaningful class, method, and variable names
- Javadoc for all public classes and methods
- Use Lombok for POJOs to reduce boilerplate
- Keep test methods small and focused

---

## 15. Contribution Guidelines
- Fork the repo and create a feature branch
- Write or update tests for any new feature or bugfix
- Run `mvn clean install` and ensure all tests pass
- Update the README if you add new features or config
- Submit a pull request with a clear description
- Follow code review feedback promptly

---

## 16. API Contract & Documentation
- [Federation API Swagger/OpenAPI Spec](https://your-api-docs-url/federation)
- [Optimus RTN/SI API Docs](https://your-api-docs-url/optimus)
- [Allure Documentation](https://docs.qameta.io/allure/)
- [TestNG Documentation](https://testng.org/doc/)
- [Rest Assured Documentation](https://rest-assured.io/)

---

## 17. Changelog
- **v1.0.0**
  - Initial enterprise-grade framework scaffolding
  - CI/CD pipeline with Jenkinsfile
  - Allure reporting and parallel execution
  - Full test suite skeletons for all categories
  - Config/environment switching and extensibility

---

## 18. Release Process
- Ensure all tests pass locally and in CI (`mvn clean install`)
- Update the changelog section in README
- Tag the release in git (e.g., `git tag v1.0.0`)
- Push tags to remote (`git push --tags`)
- Create a release in your repository manager (GitHub, GitLab, etc.)
- Attach release notes and relevant documentation
- Notify the team and update any deployment/CI configs if needed

---

## 19. Sample Test Data by Category

### Functional
```json
[
  {
    "primaryIds": [
      { "id": "919205320802", "type": "SI", "customAttributes": { "key": "ck_gender" } },
      { "id": "9818550436", "type": "RTN" }
    ]
  }
]
```

### Negative/Timeout
```json
[
  {
    "primaryIds": [
      { "id": "INVALID_SI", "type": "SI" }
    ]
  },
  {
    "primaryIds": [
      { "id": "919205320802", "type": "SI" }
    ],
    "headers": { "api-key": "WRONG_KEY" }
  }
]
```

### Business Logic
```json
[
  {
    "primaryIds": [
      { "id": "919205320802", "type": "SI", "customAttributes": { "promo": "true" } }
    ],
    "headers": { "source": "PROMOTION", "clientName": "PROMOTION_RECHARGE" }
  }
]
```

### Performance
```json
[
  {
    "primaryIds": [
      { "id": "919205320802", "type": "SI" }
    ]
  }
  // Repeat or generate 1000+ similar entries for load testing
]
```

### Edge Cases
```json
[
  { "primaryIds": [] },
  { "primaryIds": [ { "id": "!@#$%^&*()", "type": "SI" } ] },
  { "primaryIds": [ { "id": "919205320802", "type": "SI" }, { "id": "919205320802", "type": "SI" } ] }
]
```

### Retry
```json
[
  {
    "primaryIds": [ { "id": "919205320802", "type": "SI" } ],
    "simulateDownstream": "5xx"
  }
]
```

### Downstream/Optimus
```json
[
  {
    "primaryIds": [ { "id": "9818550436", "type": "RTN" } ]
  }
]
```

---

## 20. Visual Test Flow Diagram

```mermaid
graph TD
    A[TestNG DataProvider] --> B[Functional Test]
    A --> C[Negative Test]
    A --> D[Business Logic Test]
    A --> E[Performance Test]
    A --> F[Edge Case Test]
    A --> G[Retry Test]
    A --> H[Downstream Test]
    B & C & D & E & F & G & H --> I[FederationService]
    I --> J[FederationApiAdapter]
    I --> K[OptimusApiAdapter]
    J --> L[Federation API]
    K --> M[Optimus RTN/SI]
    I --> N[ConfigManager]
    B & C & D & E & F & G & H --> O[AllureUtil]
```

---

## Contact
- SDET/QA Team 

---

## 21. SDET Level 7 Interview Question List

### Automation & Framework Design
- How would you design a scalable, maintainable API automation framework for a large enterprise?
- What are the pros and cons of using Rest Assured vs. other HTTP clients in Java?
- How do you ensure thread safety and parallel execution in your test automation?
- Explain the Adapter pattern and its use in test automation frameworks.
- How do you handle dynamic test data and environment switching?
- What is the Page Object Model? How would you adapt it for API testing?
- How do you structure your test code to maximize reusability and minimize duplication?

### API Testing & Validation
- How do you validate complex nested JSON responses?
- What is schema validation and why is it important?
- How do you test negative scenarios and error handling for APIs?
- How do you simulate downstream failures or timeouts in your tests?
- How do you handle authentication and token expiry in automated API tests?
- How do you compare two large JSON responses for equality or diff?

### Performance & Reliability
- How do you design and execute API performance/load tests?
- What metrics do you track for API performance and reliability?
- How do you implement retry logic and exponential backoff in your tests?
- How do you identify and handle flaky tests in a CI/CD pipeline?

### CI/CD & Reporting
- How do you integrate your automation framework with Jenkins or other CI/CD tools?
- How do you generate and publish Allure (or other) reports in CI?
- How do you manage test execution and reporting across multiple environments?
- How do you ensure your automation is maintainable as the API evolves?

### Design Patterns & Best Practices
- What design patterns do you use in your automation frameworks and why?
- How do you enforce code quality and style in a large SDET team?
- How do you review and approve test automation pull requests?
- How do you onboard new SDETs to a complex automation codebase?

### Leadership & Strategy
- How do you drive test automation adoption across multiple teams?
- How do you balance speed and quality in a fast-paced release cycle?
- How do you measure the ROI of your automation efforts?
- How do you handle resistance to automation or process change?

--- 