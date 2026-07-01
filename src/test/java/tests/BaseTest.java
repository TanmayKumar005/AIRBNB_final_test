package tests;

import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverManager;

@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        homePage.open(ConfigReader.getAppUrl());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        DriverManager.quitDriver();
    }
}
