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

public class FederationBusinessLogicTests {
    private final FederationService service = new FederationService();

    @BeforeSuite
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @DataProvider(name = "businessLogicData")
    public Object[][] businessLogicData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "businessLogicData")
    public void testPromotionFlow(FederationRequest req) {
        Allure.step("Business logic: promotion flow");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add promotion flow validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testClientSourceRules(FederationRequest req) {
        Allure.step("Business logic: clientName + source-specific rules");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add client/source rule validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testHeaderPropagation(FederationRequest req) {
        Allure.step("Header propagation from Federation to downstream");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add header propagation validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testFallbackLogic(FederationRequest req) {
        Allure.step("Downstream returns partial data → validate fallback logic");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add fallback logic validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testDataStalenessFlag(FederationRequest req) {
        Allure.step("Data staleness flag");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add staleness flag validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testResponseFilter(FederationRequest req) {
        Allure.step("Source/client-based response filter");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add response filter validation
    }

    @Test(dataProvider = "businessLogicData")
    public void testMappingResolution(FederationRequest req) {
        Allure.step("Log every micro-decision: mapping resolution");
        FederationResponse resp = service.sendFederationRequest(req);
        Assert.assertNotNull(resp, "Response should not be null");
        Assert.assertNotNull(resp.getUserData(), "User data should not be null");
        // Add mapping resolution validation
    }
} 