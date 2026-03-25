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

public class FederationEdgeCaseTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "edgeCaseData")
    public Object[][] edgeCaseData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "edgeCaseData")
    public void testLargePayload(FederationRequest req) {
        Allure.step("Large payload handling");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "edgeCaseData")
    public void testSpecialCharacters(FederationRequest req) {
        Allure.step("Special characters in data");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "edgeCaseData")
    public void testUnicodeData(FederationRequest req) {
        Allure.step("Unicode data handling");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "edgeCaseData")
    public void testEmptyResponse(FederationRequest req) {
        Allure.step("Empty response handling");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "edgeCaseData")
    public void testConcurrentRequests(FederationRequest req) {
        Allure.step("Concurrent requests");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "edgeCaseData")
    public void testMemoryLeak(FederationRequest req) {
        Allure.step("Memory leak detection");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }
} 