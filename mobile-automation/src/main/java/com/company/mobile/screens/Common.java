package com.company.mobile.screens;

import java.io.*;
import java.net.URL;
import com.google.gson.Gson;
import in.wynk.api.pojo.API;
import in.wynk.api.pojo.BaseAPI;
import in.wynk.api.pojo.ImpressionPojo;
import in.wynk.api.pojo.LayoutHomePage.LayoutHomePage;
import in.wynk.api.pojo.LayoutHomePage.LayoutHomePageAPI;
import in.wynk.api.pojo.wcf.OfferProvision.OfferProvision;
import in.wynk.api.pojo.wcf.OfferProvision.OfferProvision.OfferStatus;
import in.wynk.common.ADBCommands;
import in.wynk.common.DriverActionUtils;
import in.wynk.common.JavaUtils;
import in.wynk.common.Utils;
import in.wynk.framework.Driver.HashMapNew;
import in.wynk.framework.DriverFactory;
import in.wynk.framework.Language;
import in.wynk.framework.OSValidator;
import in.wynk.framework.Reporting;
import in.wynk.resources.PopupNToastMsg;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.touch.offset.PointOption;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomUtils;
import org.json.JSONObject;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.SkipException;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.*;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static in.wynk.framework.Utils.convertFromJson;

public abstract class Common {
    protected AppiumDriver driver;
    protected final Logger log = LoggerFactory.getLogger(getClass());

    public Common(AppiumDriver driver) {
        this.driver = driver;
    }
    // Add any shared utility methods here as needed
}