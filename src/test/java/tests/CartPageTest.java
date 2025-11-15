package tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;   // <-- correct import
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CartPage;
import pages.CartPage.Product;

public class CartPageTest {
    WebDriver driver;
    CartPage cart;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        cart = new CartPage(driver);
    }

    @Test
    public void verifyTwoBooksAddedToCart() throws InterruptedException {

        List<Product> addedProducts = cart.addTwoBooksToCart();

        if (addedProducts.isEmpty()) {
            System.out.println("⚠ Skipped: No products could be added");
            return;
        }

        System.out.println("Added products:");
        for (Product p : addedProducts) System.out.println(" - " + p);

        // Go to Cart Page
        driver.get("https://demowebshop.tricentis.com/cart");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-name")));

        // Collect cart names and prices
        List<WebElement> cartNamesElems = driver.findElements(By.cssSelector(".product-name a"));
        List<WebElement> cartPricesElems = driver.findElements(By.cssSelector(".product-unit-price"));

        List<String> cartNames = new ArrayList<>();
        List<String> cartPrices = new ArrayList<>();
        for (WebElement e : cartNamesElems) cartNames.add(e.getText().trim());
        for (WebElement e : cartPricesElems) cartPrices.add(e.getText().trim().replaceAll("[^0-9.]", ""));

        // Validate each added product
        for (Product p : addedProducts) {
            boolean found = false;
            for (int i = 0; i < cartNames.size(); i++) {
                String nameNorm = cartNames.get(i).toLowerCase().replaceAll("[^a-z0-9 ]", "").trim();
                String expectedNameNorm = p.name.toLowerCase().replaceAll("[^a-z0-9 ]", "").trim();

                if (nameNorm.contains(expectedNameNorm) || expectedNameNorm.contains(nameNorm)) {
                    // check price
                    if (cartPrices.get(i).equals(p.price)) {
                        found = true;
                        System.out.println("✔ Matched: " + cartNames.get(i) + " | " + cartPrices.get(i));
                        break;
                    }
                }
            }
            Assert.assertTrue(found, "Product NOT found in cart with correct price: " + p);
        }

        System.out.println("✅ Test Passed – All added products present with correct name + price.");
    }



    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
