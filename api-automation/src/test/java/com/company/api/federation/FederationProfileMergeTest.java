package com.company.api.federation;

import com.company.api.federation.model.FederationRequest;
import com.company.api.federation.model.FederationResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.InputStream;
import java.util.*;


@Epic("Federation API")
@Feature("Profile Merge")
public class FederationProfileMergeTest {

    @DataProvider(name = "federationScenarios")
    public Object[][] federationScenarios() throws Exception {
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("testdata/federation_payloads.json");
        List<Map<String, Object>> data = new ObjectMapper().readValue(is, new TypeReference<List<Map<String, Object>>>(){});
        List<Object[]> result = new ArrayList<>();
        for (Map<String, Object> entry : data) {
            result.add(new Object[]{entry});
        }
        return result.toArray(new Object[0][]);
    }

    @Test(dataProvider = "federationScenarios", description = "Federation API Business-Critical Scenarios")
    @Severity(SeverityLevel.CRITICAL)
    public void testFederationBusinessScenarios(Map<String, Object> testCase) throws Exception {
        Allure.step("Scenario: " + testCase.get("description"));
        // Prepare request
        List<Map<String, Object>> primaryIds = (List<Map<String, Object>>) testCase.get("primaryIds");
        FederationRequest request = new FederationRequest();
        List<FederationRequest.PrimaryId> ids = new ArrayList<>();
        for (Map<String, Object> idMap : primaryIds) {
            FederationRequest.PrimaryId id = new FederationRequest.PrimaryId();
            id.setId((String) idMap.get("id"));
            id.setType((String) idMap.get("type"));
            if (idMap.containsKey("customAttributes")) {
                id.setCustomAttributes((Map<String, String>) idMap.get("customAttributes"));
            }
            ids.add(id);
        }
        request.setPrimaryIds(ids);
        String body = new ObjectMapper().writeValueAsString(request);
        Allure.addAttachment("Request", body);
        // Send request
        Response response = RestAssured.given()
                .baseUri(System.getProperty("federation.api.url", "https://audience-manager.india.airtel.com/adtechfederation/federation/user/profile"))
                .header("Content-Type", "application/json")
                .header("source", "PROMOTION")
                .header("clientName", "PROMOTION_RECHARGE")
                .header("version", "V1")
                .header("api-key", "OGE2YWFjZjUtZTNiYi01MDkxLTUyMGEtNTc5NDUzODJlYzIx")
                .relaxedHTTPSValidation() // Disable SSL certificate validation
                .body(body)
                .post()
                .thenReturn();
        
        // Debug logging
        System.out.println("=== API Response Debug ===");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        System.out.println("Response Headers: " + response.getHeaders());
        System.out.println("Request URL: " + response.getDetailedCookies());
        System.out.println("==========================");
        
        // Assert status code
        int expectedStatus = (int)testCase.get("expectedStatus");
        Assert.assertEquals(response.getStatusCode(), expectedStatus, "Status code should match expected [" + expectedStatus + "] but found [" + response.getStatusCode() + "]");
        Allure.addAttachment("Response", response.getBody().asString());
        // Schema validation
        // SchemaValidator.validate(response, "schema/federation_response_schema.json");
        FederationResponse profile = new ObjectMapper().readValue(response.getBody().asString(), FederationResponse.class);
        // Business assertions (expand as needed for each scenario)
        switch (String.valueOf(testCase.get("description"))) {
            case "Valid SI and RTN → Full Federation Profile Merge":
                Assert.assertNotNull(profile.getUserData(), "userData should not be null");
                Assert.assertNotNull(profile.getRuleEngineData(), "ruleEngineData should not be null");
                // Example: Check fields from both SI and RTN
                FederationResponse.UserData userData = profile.getUserData();
                FederationResponse.RuleEngineData ruleEngineData = profile.getRuleEngineData();
                Assert.assertFalse(userData.getProfiles().isEmpty(), "userData profiles should not be empty");
                Assert.assertFalse(ruleEngineData.getProfiles().isEmpty(), "ruleEngineData profiles should not be empty");
                // Check for required fields
                FederationResponse.Profile mergedProfile = userData.getProfiles().get(0);
                Assert.assertNotNull(mergedProfile.getCircle(), "circle should be present");
                Assert.assertNotNull(mergedProfile.getNba(), "nba should be present");
                Assert.assertNotNull(mergedProfile.getCustSeg(), "cust_seg should be present");
                Assert.assertNotNull(mergedProfile.getDevice(), "device should be present");
                Assert.assertNotNull(mergedProfile.getGender(), "gender should be present");
                // TODO: Add rule engine override checks
                break;
            case "Valid SI Only → Partial Federation Profile":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                Assert.assertNotNull(mergedProfile.getNba(), "nba should be present");
                Assert.assertNotNull(mergedProfile.getDevice(), "device should be present");
                Assert.assertNotNull(mergedProfile.getCustSeg(), "cust_seg should be present");
                Assert.assertNull(mergedProfile.getImei(), "imei should be null");
                Assert.assertNull(mergedProfile.getRtn(), "rtn should be null");
                Assert.assertNull(mergedProfile.getCircle(), "rtn_circle should be null");
                break;
            case "Valid RTN Only → Partial Federation Profile":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                Assert.assertNotNull(mergedProfile.getDevice(), "device should be present");
                Assert.assertNotNull(mergedProfile.getNba(), "nba should be present");
                Assert.assertNotNull(mergedProfile.getImei(), "imei should be present");
                Assert.assertNull(mergedProfile.getSi(), "si should be null");
                Assert.assertNull(mergedProfile.getCustSeg(), "cust_seg should be null");
                Assert.assertNull(mergedProfile.getGender(), "gender should be null");
                break;
            case "Gender Merge Priority → Rule Engine Overrides Optimus":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // Assume gender from Rule Engine is 'Female'
                Assert.assertEquals(mergedProfile.getGender(), "Female", "gender should be from Rule Engine");
                break;
            case "Cohort Merge Validation":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check union of cohorts, no duplicates
                break;
            case "NBA Content Merge":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check NBA content from both SI and RTN present
                break;
            case "Device Mapping Validation":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check device mapping, no duplication
                break;
            case "Circle Consistency Check":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check circle consistency and merge logic
                break;
            case "Duplicate ID De-duplication":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check no duplicate field values
                break;
            case "Custom Attributes Should Be Preserved":
                userData = profile.getUserData();
                mergedProfile = userData.getProfiles().get(0);
                // TODO: Check custom attributes are present and not dropped
                break;
            default:
                Assert.fail("Unknown scenario: " + testCase.get("description"));
        }
    }
}
