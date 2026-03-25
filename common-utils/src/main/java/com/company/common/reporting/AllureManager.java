package com.company.common.reporting;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public class AllureManager {
    public static void addAttachment(String name, String content) {
        Allure.addAttachment(name, new ByteArrayInputStream(content.getBytes()));
    }
} 