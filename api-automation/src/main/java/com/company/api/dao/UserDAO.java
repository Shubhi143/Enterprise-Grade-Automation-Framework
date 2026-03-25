package com.company.api.dao;

import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;

public class UserDAO {
    public UserResponse getUser(UserRequest request) {
        // Simulate DB or external call
        UserResponse response = new UserResponse();
        response.setStatus("success");
        response.setToken("dummy-token");
        return response;
    }
} 