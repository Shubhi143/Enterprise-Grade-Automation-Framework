package adapter;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class OptimusApiAdapter {
    private final RequestSpecification spec;

    public OptimusApiAdapter() {
        ConfigManager cfg = ConfigManager.getInstance();
        spec = new RequestSpecBuilder()
            .setBaseUri(cfg.get("optimus.baseUrl"))
            .addHeader("subscriberCode", cfg.get("optimus.subscriberCode"))
            .build();
    }

    public Response getByRtn(String rtn) {
        return given().spec(spec).get("/services?rtn=" + rtn);
    }
    public Response getBySi(String si) {
        return given().spec(spec).get("/services/" + si);
    }
} 