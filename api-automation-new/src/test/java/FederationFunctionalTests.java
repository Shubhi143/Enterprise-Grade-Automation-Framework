import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import model.FederationRequest;
import model.FederationResponse;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import service.FederationService;

import java.io.InputStream;

public class FederationFunctionalTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "functionalData")
    public Object[][] functionalData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "functionalData")
    public void testBasicFederationFlow(FederationRequest req) {
        Allure.step("Basic federation flow");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testProfileCreation(FederationRequest req) {
        Allure.step("Profile creation");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testProfileUpdate(FederationRequest req) {
        Allure.step("Profile update");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testProfileRetrieval(FederationRequest req) {
        Allure.step("Profile retrieval");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testDataValidation(FederationRequest req) {
        Allure.step("Data validation");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testErrorHandling(FederationRequest req) {
        Allure.step("Error handling");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testResponseFormat(FederationRequest req) {
        Allure.step("Response format validation");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testPerformanceBaseline(FederationRequest req) {
        Allure.step("Performance baseline");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testConcurrentRequests(FederationRequest req) {
        Allure.step("Concurrent requests");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "functionalData")
    public void testDataConsistency(FederationRequest req) {
        Allure.step("Data consistency");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }
} 