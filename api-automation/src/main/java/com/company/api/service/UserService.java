package com.company.api.service;

import com.company.api.adapter.UserAdapter;
import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;

public class UserService {
    private UserAdapter adapter = new UserAdapter();
    public UserResponse login(UserRequest request) {
        return adapter.adapt(request);
    }
} 