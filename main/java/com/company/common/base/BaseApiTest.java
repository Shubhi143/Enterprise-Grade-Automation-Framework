package com.company.common.base;

import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    @BeforeClass
    public void setupApi() {
        requestSpec = new RequestSpecBuilder()
            .setBaseUri(System.getProperty("api.base.url", "https://api.example.com"))
            .build();
        responseSpec = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .build();
    }
} 