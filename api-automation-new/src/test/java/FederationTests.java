import com.fasterxml.jackson.databind.ObjectMapper;
import model.FederationRequest;
import model.FederationResponse;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import service.FederationService;

import java.io.InputStream;

public class FederationTests {
    private final FederationService service = new FederationService();

    @DataProvider(name = "federationData")
    public Object[][] federationData() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/federationData.json");
        FederationRequest[] data = new ObjectMapper().readValue(is, FederationRequest[].class);
        Object[][] result = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) result[i][0] = data[i];
        return result;
    }

    @Test(dataProvider = "federationData")
    public void testFederationProfile(FederationRequest req) {
        FederationResponse response = service.createUserProfile(req);
        Assert.assertNotNull(response, "Response should not be null");
        Assert.assertNotNull(response.getUserData(), "User data should not be null");
        // Add schema validation, business logic, etc.
    }

    @Test
    public void testGetUserProfile() {
        String userId = "test-user-123";
        FederationResponse response = service.getUserProfile(userId);
        Assert.assertNotNull(response, "Response should not be null");
    }

    @Test
    public void testUpdateUserProfile() {
        String userId = "test-user-123";
        FederationRequest request = new FederationRequest(); // Add test data
        FederationResponse response = service.updateUserProfile(userId, request);
        Assert.assertNotNull(response, "Response should not be null");
    }
} 