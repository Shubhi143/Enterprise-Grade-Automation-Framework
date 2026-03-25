package utils;

import model.FederationResponse;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ResponseMapper {
    private final ObjectMapper objectMapper;

    public ResponseMapper() {
        this.objectMapper = new ObjectMapper();
    }

    public FederationResponse mapToFederationResponse(Response response) {
        try {
            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                return objectMapper.readValue(response.getBody().asString(), FederationResponse.class);
            } else {
                // For error responses, return null or throw exception based on your error handling strategy
                throw new RuntimeException("API call failed with status: " + response.getStatusCode());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse response: " + e.getMessage(), e);
        }
    }
} 