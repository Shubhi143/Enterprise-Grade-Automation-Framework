package com.company.api.adapter;

import com.company.api.dao.UserDAO;
import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;

public class UserAdapter {
    private UserDAO userDAO = new UserDAO();
    public UserResponse adapt(UserRequest request) {
        return userDAO.getUser(request);
    }
} 