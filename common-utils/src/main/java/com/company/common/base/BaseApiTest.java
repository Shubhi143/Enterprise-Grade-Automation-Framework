package com.company.common.base;

import com.company.common.config.ConfigManager;
import com.company.common.logging.CustomLoggerFactory;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import org.slf4j.Logger;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {
    protected Logger logger;

    @BeforeClass
    @Step("Setup RestAssured and Logger")
    public void setUpApi() {
        logger = CustomLoggerFactory.getLogger(this.getClass());
        RestAssured.baseURI = ConfigManager.getApiBaseUrl();
        logger.info("RestAssured baseURI set: {}", RestAssured.baseURI);
    }
} 