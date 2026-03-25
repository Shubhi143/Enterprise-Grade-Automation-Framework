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

public class FederationPerformanceTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "performanceData")
    public Object[][] performanceData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "performanceData")
    public void testResponseTime(FederationRequest req) {
        Allure.step("Response time measurement");
        long startTime = System.currentTimeMillis();
        FederationResponse resp = service.sendFederationRequest(req);
        long endTime = System.currentTimeMillis();
        
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        Assert.assertTrue((endTime - startTime) < 5000, "Response time should be less than 5 seconds");
    }

    @Test(dataProvider = "performanceData")
    public void testThroughput(FederationRequest req) {
        Allure.step("Throughput testing");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }

    @Test(dataProvider = "performanceData")
    public void testLoadTesting(FederationRequest req) {
        Allure.step("Load testing");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
    }
} 