package pages;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
	 WebDriver driver;

	    public RegistrationPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Navigate to registration page
	    public void goToRegistrationPage() {
	        driver.findElement(By.linkText("Register")).click();
	    }

	    // Fill registration form (leave one field empty)
	    public void fillRegistrationForm(String firstName, String lastName, String email, String password) {
	        driver.findElement(By.id("FirstName")).clear();
	        if (firstName != null) driver.findElement(By.id("FirstName")).sendKeys(firstName);

	        driver.findElement(By.id("LastName")).clear();
	        if (lastName != null) driver.findElement(By.id("LastName")).sendKeys(lastName);

	        driver.findElement(By.id("Email")).clear();
	        if (email != null) driver.findElement(By.id("Email")).sendKeys(email);

	        driver.findElement(By.id("Password")).clear();
	        if (password != null) driver.findElement(By.id("Password")).sendKeys(password);

	        driver.findElement(By.id("ConfirmPassword")).clear();
	        if (password != null) driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
	    }

	    // Click register button
	    public void clickRegister() {
	        driver.findElement(By.id("register-button")).click();
	    }

	    // Get error message
	    public String getErrorMessage() {
	        try {
	            return driver.findElement(By.cssSelector(".field-validation-error")).getText().trim();
	        } catch (Exception e) {
	            return "";
	        }
	    }

	    // Take screenshot
	    public void takeScreenshot(String filename) {
	        try {
	            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            File destFile = new File("screenshots/" + filename);
	            FileUtils.copyFile(srcFile, destFile);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
}
