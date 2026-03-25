package controller;

import model.FederationRequest;
import model.FederationResponse;
import service.FederationService;

public class FederationController {
    private final FederationService service = new FederationService();

    public FederationResponse createUserProfile(FederationRequest request) {
        // Add orchestration, input mapping, etc. as needed
        return service.createUserProfile(request);
    }

    public FederationResponse updateUserProfile(String userId, FederationRequest request) {
        return service.updateUserProfile(userId, request);
    }

    public FederationResponse getUserProfile(String userId) {
        return service.getUserProfile(userId);
    }
} 