package dao;

import adapter.FederationApiAdapter;
import model.FederationRequest;
import model.FederationResponse;
import io.restassured.response.Response;
import utils.ResponseMapper;

public class FederationDAO {
    private final FederationApiAdapter adapter;
    private final ResponseMapper responseMapper;

    public FederationDAO() {
        this.adapter = new FederationApiAdapter();
        this.responseMapper = new ResponseMapper();
    }

    public FederationResponse createUserProfile(FederationRequest request) {
        // Business logic for profile creation
        validateRequest(request);
        
        // Make the API call
        Response response = adapter.postProfile(request);
        
        // Handle response and map to domain object
        return responseMapper.mapToFederationResponse(response);
    }

    public FederationResponse updateUserProfile(String userId, FederationRequest request) {
        // Business logic for profile update
        validateRequest(request);
        validateUserId(userId);
        
        Response response = adapter.putProfile(userId, request);
        return responseMapper.mapToFederationResponse(response);
    }

    public FederationResponse getUserProfile(String userId) {
        // Business logic for profile retrieval
        validateUserId(userId);
        
        Response response = adapter.getProfile(userId);
        return responseMapper.mapToFederationResponse(response);
    }

    private void validateRequest(FederationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        // Add more validation logic as needed
    }

    private void validateUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
    }
} 