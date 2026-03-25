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

public class FederationNegativeTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "negativeData")
    public Object[][] negativeData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "negativeData")
    public void testNullRequest(FederationRequest req) {
        Allure.step("Null request handling");
        try {
            FederationResponse resp = service.sendFederationRequest(null);
            Assert.fail("Should have thrown exception for null request");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test(dataProvider = "negativeData")
    public void testEmptyPrimaryIds(FederationRequest req) {
        Allure.step("Empty primary IDs");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testInvalidPrimaryId(FederationRequest req) {
        Allure.step("Invalid primary ID");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testMissingSource(FederationRequest req) {
        Allure.step("Missing source");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testInvalidClientName(FederationRequest req) {
        Allure.step("Invalid client name");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testInvalidVersion(FederationRequest req) {
        Allure.step("Invalid version");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testInvalidApiKey(FederationRequest req) {
        Allure.step("Invalid API key");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }

    @Test(dataProvider = "negativeData")
    public void testMalformedRequest(FederationRequest req) {
        Allure.step("Malformed request");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
    }
} 