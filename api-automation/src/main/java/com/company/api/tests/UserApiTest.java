package com.company.api.tests;

import com.company.api.controller.UserController;
import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;
import com.company.common.base.BaseApiTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserApiTest extends BaseApiTest {
    @Test
    public void testLoginApi() {
        UserRequest request = new UserRequest();
        request.setUsername("testuser");
        request.setPassword("password");
        UserController controller = new UserController();
        UserResponse response = controller.login(request);
        Assert.assertEquals(response.getStatus(), "success");
        Assert.assertNotNull(response.getToken());
    }
} 