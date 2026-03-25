import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import model.FederationRequest;
import model.FederationResponse;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.RetryAnalyzer;

import java.io.InputStream;
import service.FederationService;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class FederationRetryTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "retryData")
    public Object[][] retryData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "retryData", retryAnalyzer = RetryAnalyzer.class)
    public void testRetryOnFailure(FederationRequest req) {
        Allure.step("Retry on failure");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "retryData", retryAnalyzer = RetryAnalyzer.class)
    public void testRetryOnTimeout(FederationRequest req) {
        Allure.step("Retry on timeout");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }
} 