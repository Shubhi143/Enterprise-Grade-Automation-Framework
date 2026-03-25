package com.company.api.adapter;

import com.company.api.model.UserRequest;
import com.company.api.model.UserResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAdapterTest {
    @Test
    public void testAdaptReturnsResponse() {
        UserAdapter adapter = new UserAdapter();
        UserRequest request = new UserRequest();
        // Optionally set fields on request if needed
        UserResponse response = adapter.adapt(request);
        Assert.assertNotNull(response, "UserAdapter.adapt should return a non-null response");
    }
} 