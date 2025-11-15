package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import dev.failsafe.internal.util.Assert;

public class HomePage {

    private WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    //Method for Register
    // Locator for Register link 
    private By registerLink = By.linkText("Register");
    
    // Action: click Register link
    public void goToRegisterPage() {
        driver.findElement(registerLink).click();
    }
    
    
    //Method for Register
    // Locator for login link
    private By loginrLink = By.linkText("Log in");
    
    // Action: click Login link
    public void goTologinrLinkpage() {
        driver.findElement(loginrLink).click();
    }
    
    // Main page top categories
    private By mainCategories = By.cssSelector("ul.top-menu > li > a");
    
    public void printAllCategoryNames() {
        List<WebElement> categories = driver.findElements(mainCategories);
        System.out.println("Main Categories on Homepage:");
        for (WebElement cat : categories) {
            System.out.println(" - " + cat.getText());
        }
    }
    
    private By mainCategoriesTraverse = By.cssSelector("ul.top-menu > li > a");

    // Method to get all category elements
    public List<WebElement> getAllCategoryElements() {
        return driver.findElements(mainCategoriesTraverse);
    }
    
    //Search box 
    By searchBox = By.id("small-searchterms");
    By searchButton = By.cssSelector("input[value='Search']");
    By searchResults = By.cssSelector(".product-item");
    
	 // Method to check if search bar is visible
    public boolean isSearchBarVisible() {
        return driver.findElement(searchBox).isDisplayed();
    }
    
    // Method to perform a search
    public void searchForItem(String item) {
        WebElement searchField = driver.findElement(searchBox);
        searchField.clear();
        searchField.sendKeys(item);
        driver.findElement(searchButton).click();
    }

    // Method to get number of results
    public int getNumberOfSearchResults() {
        List<WebElement> results = driver.findElements(searchResults);
        return results.size();
    }
    
    // Method to check recently viewed
    public String viewFirstProductAndGetName() {
        WebElement firstProduct = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-item h2 a")));

        String firstProductName = firstProduct.getText();
        firstProduct.click();

        // Wait for product page title
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-name h1")));

        // Go back to homepage
        driver.navigate().back();

        // Wait until homepage is back
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".block-recently-viewed-products")));

        return firstProductName;
    }

    public boolean isProductInRecentlyViewed(String productName) {
        List<WebElement> recentlyViewed = driver.findElements(By.cssSelector(".block-recently-viewed-products li a"));
        for (WebElement item : recentlyViewed) {
            if (item.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
    
    private By footerLinks = By.cssSelector("div.footer a");

	 // Get all footer link elements
	 public List<WebElement> getFooterLinks() {
	     return driver.findElements(footerLinks);
	 }
	
	 // Click all footer links one by one and return their titles
	 public List<String> clickAllFooterLinks() {
	     List<WebElement> links = driver.findElements(footerLinks);
	     List<String> visitedTitles = new ArrayList<>();
	
	     for (int i = 0; i < links.size(); i++) {
	         WebElement link = links.get(i);
	         String linkText = link.getText().trim();
	
	         // Some links might be hidden or empty
	         if (linkText.isEmpty()) continue;
	
	         System.out.println("Clicking footer link: " + linkText);
	
	         String originalWindow = driver.getWindowHandle();
	         link.click();
	
	         // Handle potential new tab
	         for (String window : driver.getWindowHandles()) {
	             driver.switchTo().window(window);
	         }
	
	         // Wait for page title
	         try {
	             new WebDriverWait(driver, Duration.ofSeconds(5))
	                 .until(ExpectedConditions.titleIs(driver.getTitle()));
	         } catch (Exception e) {
	             System.out.println("⚠️ Title load timeout for: " + linkText);
	         }
	
	         String title = driver.getTitle();
	         visitedTitles.add(title);
	         System.out.println("Visited: " + title);
	
	         // Go back to homepage (or close tab)
	         if (driver.getWindowHandles().size() > 1) {
	             driver.close();
	             driver.switchTo().window(originalWindow);
	         } else {
	             driver.navigate().back();
	         }
	
	         // Re-locate footer links again after navigation
	         links = driver.findElements(footerLinks);
	     }
	
	     return visitedTitles;
	 }
    
}
