package service;

import dao.FederationDAO;
import model.FederationRequest;
import model.FederationResponse;
import utils.LoggerUtil;
import org.slf4j.Logger;

import java.util.List;

public class FederationService {
    private static final Logger logger = LoggerUtil.getLogger(FederationService.class);
    private final FederationDAO federationDAO;

    // Constructor with dependency injection
    public FederationService(FederationDAO federationDAO) {
        this.federationDAO = federationDAO;
    }

    // Default constructor for convenience
    public FederationService() {
        this(new FederationDAO());
    }

    /**
     * Creates a new user profile in the federation system
     * @param request The federation request containing user profile data
     * @return FederationResponse with the created profile
     * @throws IllegalArgumentException if request validation fails
     * @throws RuntimeException if API call fails
     */
    public FederationResponse createUserProfile(FederationRequest request) {
        logger.info("Creating user profile with request: {}", request);
        
        try {
            // Business validation
            validateCreateRequest(request);
            
            // Business logic - check if profile already exists
            if (profileExists(request)) {
                logger.warn("Profile already exists for primary IDs: {}", 
                    extractPrimaryIds(request));
                throw new IllegalArgumentException("Profile already exists for the given primary IDs");
            }
            
            // Call DAO layer
            FederationResponse response = federationDAO.createUserProfile(request);
            
            // Post-processing business logic
            enrichResponseWithMetadata(response, "CREATED");
            
            logger.info("Successfully created user profile. Response: {}", response);
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to create user profile: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Updates an existing user profile in the federation system
     * @param userId The user ID to update
     * @param request The federation request containing updated profile data
     * @return FederationResponse with the updated profile
     * @throws IllegalArgumentException if request validation fails
     * @throws RuntimeException if API call fails
     */
    public FederationResponse updateUserProfile(String userId, FederationRequest request) {
        logger.info("Updating user profile for userId: {} with request: {}", userId, request);
        
        try {
            // Business validation
            validateUpdateRequest(userId, request);
            
            // Business logic - check if profile exists before updating
            if (!profileExists(request)) {
                logger.warn("Profile does not exist for userId: {}", userId);
                throw new IllegalArgumentException("Profile does not exist for the given user ID");
            }
            
            // Call DAO layer
            FederationResponse response = federationDAO.updateUserProfile(userId, request);
            
            // Post-processing business logic
            enrichResponseWithMetadata(response, "UPDATED");
            
            logger.info("Successfully updated user profile. Response: {}", response);
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to update user profile: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Retrieves a user profile from the federation system
     * @param userId The user ID to retrieve
     * @return FederationResponse with the user profile
     * @throws IllegalArgumentException if userId validation fails
     * @throws RuntimeException if API call fails
     */
    public FederationResponse getUserProfile(String userId) {
        logger.info("Retrieving user profile for userId: {}", userId);
        
        try {
            // Business validation
            validateUserId(userId);
            
            // Call DAO layer
            FederationResponse response = federationDAO.getUserProfile(userId);
            
            // Post-processing business logic
            enrichResponseWithMetadata(response, "RETRIEVED");
            
            logger.info("Successfully retrieved user profile. Response: {}", response);
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to retrieve user profile: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Sends a federation request (generic method for testing)
     * @param request The federation request to send
     * @return FederationResponse with the result
     */
    public FederationResponse sendFederationRequest(FederationRequest request) {
        logger.info("Sending federation request: {}", request);
        
        try {
            // Business validation
            validateCreateRequest(request);
            
            // Call DAO layer
            FederationResponse response = federationDAO.createUserProfile(request);
            
            // Post-processing business logic
            enrichResponseWithMetadata(response, "SENT");
            
            logger.info("Successfully sent federation request. Response: {}", response);
            return response;
            
        } catch (Exception e) {
            logger.error("Failed to send federation request: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Validates the create request for business rules
     */
    private void validateCreateRequest(FederationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        
        if (request.getPrimaryIds() == null || request.getPrimaryIds().isEmpty()) {
            throw new IllegalArgumentException("Primary IDs cannot be null or empty");
        }
        
        // Validate each primary ID
        for (FederationRequest.PrimaryId primaryId : request.getPrimaryIds()) {
            if (primaryId.getId() == null || primaryId.getId().trim().isEmpty()) {
                throw new IllegalArgumentException("Primary ID value cannot be null or empty");
            }
            if (primaryId.getType() == null || primaryId.getType().trim().isEmpty()) {
                throw new IllegalArgumentException("Primary ID type cannot be null or empty");
            }
        }
        
        logger.debug("Create request validation passed");
    }

    /**
     * Validates the update request for business rules
     */
    private void validateUpdateRequest(String userId, FederationRequest request) {
        validateUserId(userId);
        validateCreateRequest(request); // Reuse create validation
        logger.debug("Update request validation passed");
    }

    /**
     * Validates the user ID for business rules
     */
    private void validateUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        
        // Add any specific business rules for user ID format
        if (!userId.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException("User ID contains invalid characters");
        }
        
        logger.debug("User ID validation passed: {}", userId);
    }

    /**
     * Checks if a profile already exists for the given request
     */
    private boolean profileExists(FederationRequest request) {
        // This is a placeholder for business logic
        // In a real implementation, you might check against a database or cache
        logger.debug("Checking if profile exists for primary IDs: {}", extractPrimaryIds(request));
        return false; // Placeholder - always return false for now
    }

    /**
     * Extracts primary IDs from request for logging
     */
    private String extractPrimaryIds(FederationRequest request) {
        if (request.getPrimaryIds() == null) {
            return "null";
        }
        
        StringBuilder sb = new StringBuilder();
        for (FederationRequest.PrimaryId primaryId : request.getPrimaryIds()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(primaryId.getType()).append(":").append(primaryId.getId());
        }
        return sb.toString();
    }

    /**
     * Enriches the response with additional metadata
     */
    private void enrichResponseWithMetadata(FederationResponse response, String operation) {
        if (response != null) {
            // Add operation metadata
            if (response.getUserData() != null && response.getUserData().getProfiles() != null) {
                for (FederationResponse.Profile profile : response.getUserData().getProfiles()) {
                    // Add operation timestamp or other metadata as needed
                    logger.debug("Enriched profile with operation: {}", operation);
                }
            }
        }
    }
} 