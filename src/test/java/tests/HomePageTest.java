package tests;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import pages.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HomePageTest {
    WebDriver driver;
    HomePage home;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        home = new HomePage(driver);
    }

    @Test
    public void testRegisterLinkNavigation() throws InterruptedException {
        home.goToRegisterPage();
        Thread.sleep(10000);

        String expectedUrl = "https://demowebshop.tricentis.com/register";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Register link did not navigate to correct URL!");
        Thread.sleep(10000);
    }

    @Test
    public void testloginLinkNavigation() throws InterruptedException {
        home.goTologinrLinkpage();
        Thread.sleep(10000);

        String expectedUrl = "https://demowebshop.tricentis.com/login";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Register link did not navigate to correct URL!");
        Thread.sleep(10000);
    }

    @Test
    public void testPrintAllCategories() throws InterruptedException {
        home.printAllCategoryNames();
        Thread.sleep(10000);
    }

    @Test
    public void testClickAllCategoriesAndCheckProducts() throws InterruptedException {
        List<WebElement> categories = home.getAllCategoryElements();
        System.out.println("Total categories found: " + categories.size());

        for (int i = 0; i < categories.size(); i++) {
            categories = home.getAllCategoryElements();
            WebElement category = categories.get(i);

            String categoryName = category.getText();
            System.out.println("Clicking category: " + categoryName);
            category.click();
            Thread.sleep(10000);

            List<WebElement> products = driver.findElements(By.cssSelector(".product-item"));
            System.out.println(categoryName + " has " + products.size() + " products.");
            Assert.assertTrue(products.size() >= 3, "Less than 3 products found in category: " + categoryName);

            driver.navigate().back();
            Thread.sleep(10000);
        }
    }

    @Test
    public void testSearchBarFunctionality() throws InterruptedException {
        Assert.assertTrue(home.isSearchBarVisible(), "Search bar is not visible!");

        String searchQuery1 = "computer";
        home.searchForItem(searchQuery1);
        Thread.sleep(10000);

        String searchQuery2 = "Laptop";
        home.searchForItem(searchQuery2);
        Thread.sleep(10000);

        String currentUrl1 = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl1.contains("search?q=" + searchQuery1), "URL did not update after search!");

        String currentUrl2 = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl2.contains("search?q=" + searchQuery2), "URL did not update after search!");

        int resultsCount1 = home.getNumberOfSearchResults();
        Assert.assertTrue(resultsCount1 > 0, "No results found for " + searchQuery1);

        int resultsCount2 = home.getNumberOfSearchResults();
        Assert.assertTrue(resultsCount2 > 0, "No results found for " + searchQuery2);

        System.out.println("✅ Search test passed. Found " + resultsCount1 + " results for '" + searchQuery1 + "'.");
        System.out.println("✅ Search test passed. Found " + resultsCount2 + " results for '" + searchQuery2 + "'.");
        Thread.sleep(10000);
    }

    @Test
    public void testRecentlyViewedProduct() throws InterruptedException {
        HomePage home = new HomePage(driver);
        String viewedProduct = home.viewFirstProductAndGetName();
        Thread.sleep(10000);

        boolean found = home.isProductInRecentlyViewed(viewedProduct);
        Assert.assertTrue(found, "Recently viewed product not found in list!");
        Thread.sleep(10000);
    }

    @Test
    public void testFooterLinksNavigation() throws InterruptedException {
        List<String> titles = home.clickAllFooterLinks();
        Thread.sleep(10000);

        Assert.assertTrue(titles.size() > 0, "No footer links navigated successfully!");
        System.out.println("✅ Footer link test completed. Visited " + titles.size() + " pages.");
        Thread.sleep(10000);
    }

    // Take screenshot if test fails
    @AfterMethod
    public void captureScreenshotOnFailure(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);

                String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
                String fileName = result.getName() + "_" + timestamp + ".png";

                File dest = new File(System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + fileName);
                dest.getParentFile().mkdirs(); // Ensure directory exists
                FileHandler.copy(src, dest);

                System.out.println("📸 Screenshot saved for failed test: " + dest.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("⚠️ Error while saving screenshot: " + e.getMessage());
            }
        }
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
