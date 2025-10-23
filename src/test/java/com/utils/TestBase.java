package com.utils;

import java.io.File;
import java.nio.file.Paths;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.*;

public class TestBase {
    protected Playwright playwright;
    protected Browser browser;
    protected static Page page;
    private String baseUrl = ConfigReader.readPropertyFileData("baseUrl", "config");

    @BeforeMethod
    public void setup() {
    	
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
            .setHeadless(false)
            .setSlowMo(100));
        page = browser.newPage();
        page.navigate(baseUrl);
    }
    
    @Test
    public static String captureScreenshot(String testName) {
        String path = "./target/screenshots/" + testName + ".png";
        new File("./target/screenshots").mkdirs(); 
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)));
        return path;
    }

    @AfterMethod
    public void tearDown() {
        page.close();
        browser.close();
        playwright.close();
    }
    
    
}