package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.RegistrationPage;

public class RegistrationPageTest {
    WebDriver driver;
    RegistrationPage regPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        regPage = new RegistrationPage(driver);
    }

    @Test
    public void negativeRegistrationTest_FirstNameEmpty() {
        regPage.goToRegistrationPage();

        // Leave First Name empty
        regPage.fillRegistrationForm("", "Smith", "testemail123@example.com", "Password123");

        regPage.clickRegister();

        String errorMsg = regPage.getErrorMessage();
        System.out.println("Captured error message: " + errorMsg);

        // Validate error message exists
        try {
            Assert.assertTrue(errorMsg.length() > 0, "Error message should appear for empty First Name");
        } catch (AssertionError e) {
            regPage.takeScreenshot("registration_failure.png");
            throw e;
        }
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
