package adapter;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class FederationApiAdapter {
    private final RequestSpecification spec;

    public FederationApiAdapter() {
        ConfigManager cfg = ConfigManager.getInstance();
        spec = new RequestSpecBuilder()
            .setBaseUri(cfg.get("federation.baseUrl"))
            .addHeader("Content-Type", "application/json")
            .addHeader("source", cfg.get("federation.source"))
            .addHeader("clientName", cfg.get("federation.clientName"))
            .addHeader("version", cfg.get("federation.version"))
            .addHeader("api-key", cfg.get("federation.apiKey"))
            .build();
    }

    public Response postProfile(Object body) {
        return given().spec(spec).body(body).post("/federation/user/profile");
    }

    public Response putProfile(String userId, Object body) {
        return given().spec(spec).body(body).put("/federation/user/profile/" + userId);
    }

    public Response getProfile(String userId) {
        return given().spec(spec).get("/federation/user/profile/" + userId);
    }
} 