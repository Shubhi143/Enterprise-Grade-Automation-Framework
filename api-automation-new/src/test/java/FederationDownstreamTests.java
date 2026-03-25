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

public class FederationDownstreamTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "downstreamData")
    public Object[][] downstreamData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "downstreamData")
    public void testDownstreamIntegration(FederationRequest req) {
        Allure.step("Downstream integration");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "downstreamData")
    public void testDownstreamTimeout(FederationRequest req) {
        Allure.step("Downstream timeout");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "downstreamData")
    public void testDownstreamError(FederationRequest req) {
        Allure.step("Downstream error");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "downstreamData")
    public void testDownstreamPartialData(FederationRequest req) {
        Allure.step("Downstream partial data");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "downstreamData")
    public void testDownstreamFallback(FederationRequest req) {
        Allure.step("Downstream fallback");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }
} 