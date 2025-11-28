package tests;

import com.google.gson.JsonObject;
import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverManager;

import java.util.Properties;

public class BaseTest {

    protected WebDriver driver;
    protected Properties config;
    protected JsonObject validCredentials;

    @BeforeSuite
    public void loadConfigFiles() {
        try {
            config = ConfigReader.loadProperties("src/test/resources/Config/config.properties");
            validCredentials = ConfigReader.loadJsonConfig("src/test/resources/dataFiles/validCredentials.json");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //JsonConfig = ConfigReader.loadJsonConfig("src/test/resources/Config/loginDetails.json");
    }


    @BeforeTest
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get(config.getProperty("baseUrl"));
    }

    @Test
    public void baseTest() {
        // This is a placeholder for actual test methods.
        // You can add your test logic here or in separate test classes.
        System.out.println("Base test is running.");
    }

    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
