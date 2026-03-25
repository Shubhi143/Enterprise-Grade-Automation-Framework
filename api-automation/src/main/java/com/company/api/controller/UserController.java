package com.company.api.controller;

import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;
import com.company.api.service.UserService;

public class UserController {
    private UserService service = new UserService();
    public UserResponse login(UserRequest request) {
        return service.login(request);
    }
} 