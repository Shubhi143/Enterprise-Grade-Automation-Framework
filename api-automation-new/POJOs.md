# POJO Classes Documentation

## Overview
This document describes all the POJO (Plain Old Java Object) classes used in the enterprise API automation framework. These classes provide type safety, make assertions easy, and allow for automatic JSON serialization/deserialization.

## POJO Classes

### 1. FederationRequest
**File:** `model/FederationRequest.java`
**Purpose:** Represents the request structure for Federation API calls

**Fields:**
- `primaryIds` (List<PrimaryId>): List of primary identifiers
- `source` (String): Source of the request
- `clientName` (String): Client name
- `version` (String): API version
- `metadata` (Map<String, Object>): Additional metadata

**Nested Class:**
- `PrimaryId`: Represents individual primary identifier
  - `id` (String): Unique identifier
  - `type` (String): Type of identifier
  - `customAttributes` (Map<String, Object>): Custom attributes
  - `status` (String): Status of the identifier
  - `createdDate` (String): Creation date
  - `updatedDate` (String): Last update date

### 2. FederationResponse
**File:** `model/FederationResponse.java`
**Purpose:** Represents the response structure from Federation API calls

**Fields:**
- `ruleEngineData` (RuleEngineData): Rule engine data
- `userData` (UserData): User data

**Nested Classes:**
- `RuleEngineData`: Contains profile information from rule engine
- `UserData`: Contains user profile information
- `Profile`: Represents individual profile data
  - `id` (String): Profile ID
  - `type` (String): Profile type
  - `gender` (String): Gender information
  - `circle` (String): Circle information
  - `nba` (String): NBA information
  - `cust_seg` (String): Customer segment
  - `imei` (String): IMEI number
  - `device` (String): Device information
  - `customAttributes` (Map<String, Object>): Custom attributes

### 3. ApiResponse (Generic)
**File:** `model/ApiResponse.java`
**Purpose:** Generic response wrapper for all API calls

**Fields:**
- `success` (boolean): Indicates if the request was successful
- `statusCode` (int): HTTP status code
- `message` (String): Response message
- `data` (T): Generic response data
- `timestamp` (String): Response timestamp
- `requestId` (String): Unique request identifier
- `metadata` (Map<String, Object>): Additional metadata

### 4. ErrorResponse
**File:** `model/ErrorResponse.java`
**Purpose:** Represents error responses from API calls

**Fields:**
- `errorCode` (String): Error code
- `errorMessage` (String): Error message
- `errorType` (String): Type of error
- `timestamp` (String): Error timestamp
- `requestId` (String): Request identifier
- `path` (String): API path that caused the error
- `details` (Map<String, Object>): Additional error details

### 5. UserProfile
**File:** `model/UserProfile.java`
**Purpose:** Represents user profile information

**Fields:**
- `userId` (String): Unique user identifier
- `userName` (String): User name
- `email` (String): User email
- `phoneNumber` (String): Phone number
- `status` (String): User status
- `createdDate` (String): Account creation date
- `updatedDate` (String): Last update date
- `attributes` (Map<String, Object>): User attributes
- `roles` (List<String>): User roles
- `permissions` (List<String>): User permissions

### 6. TestData
**File:** `model/TestData.java`
**Purpose:** Represents test data for data-driven testing

**Fields:**
- `testId` (String): Unique test identifier
- `testName` (String): Test name
- `description` (String): Test description
- `environment` (String): Test environment
- `requestData` (Map<String, Object>): Request data for the test
- `expectedResponse` (Map<String, Object>): Expected response data
- `testParameters` (Map<String, Object>): Test parameters
- `enabled` (boolean): Whether the test is enabled
- `category` (String): Test category
- `priority` (int): Test priority

## Usage Examples

### Creating a Federation Request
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

### Creating a Generic API Response
```java
ApiResponse<UserProfile> response = ApiResponse.<UserProfile>builder()
    .success(true)
    .statusCode(200)
    .message("Success")
    .data(userProfile)
    .timestamp("2024-01-01T00:00:00Z")
    .requestId("req-123")
    .build();
```

### Creating Test Data
```java
TestData testData = TestData.builder()
    .testId("TC001")
    .testName("Create User Profile")
    .description("Test creating a new user profile")
    .environment("PREPROD")
    .requestData(Map.of("userId", "user123"))
    .expectedResponse(Map.of("status", "success"))
    .enabled(true)
    .category("SMOKE")
    .priority(1)
    .build();
```

## Benefits of Using POJOs

✅ **Type Safety**: Compile-time checking prevents runtime errors  
✅ **Auto Serialization**: Jackson automatically converts to/from JSON  
✅ **Clean Code**: Makes test code more readable and maintainable  
✅ **IDE Support**: Auto-completion and refactoring support  
✅ **Validation**: Can add validation annotations for data integrity  
✅ **Documentation**: Self-documenting code structure  
✅ **Reusability**: Can be reused across different test scenarios  

## Best Practices

1. **Use Builder Pattern**: Use `@Builder` for complex object creation
2. **Include All Fields**: Add all necessary fields for comprehensive testing
3. **Use Nested Classes**: For complex nested JSON structures
4. **Add Validation**: Use validation annotations where appropriate
5. **Use Generic Types**: For reusable response wrappers
6. **Include Metadata**: Add metadata fields for extensibility
7. **Use Lombok**: Reduce boilerplate code with Lombok annotations

This POJO structure provides a solid foundation for enterprise-level API automation with type safety, maintainability, and extensibility. 