package com.company.common.reporting;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public class AllureManager {
    public static void attachText(String name, String content) {
        Allure.addAttachment(name, content);
    }
    public static void attachScreenshot(String name, byte[] screenshot) {
        Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
    }
} 