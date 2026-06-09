package com.todo.qacart.base;

import com.todo.qacart.factory.DriverFactory;
import com.todo.qacart.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new DriverFactory().initializeDriver();
        driver.get(ConfigReader.getProperty("url"));
    }
    @AfterMethod
    public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }
    }

