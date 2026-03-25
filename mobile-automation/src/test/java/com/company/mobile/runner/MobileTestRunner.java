package com.company.mobile.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.company.mobile.steps",
    plugin = {"pretty", "html:target/cucumber-reports"}
)
public class MobileTestRunner extends AbstractTestNGCucumberTests {} 