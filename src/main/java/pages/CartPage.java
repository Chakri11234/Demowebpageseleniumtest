package pages;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public static class Product {
        public String name;
        public String price;
        public String url;

        public Product(String name, String price, String url) {
            this.name = name;
            this.price = price;
            this.url = url;
        }

        @Override
        public String toString() {
            return "Product{name='" + name + "', price='" + price + "', url='" + url + "'}";
        }
    }

    // Log skipped product
    public void writeReport(String message) {
        try {
            FileWriter fw = new FileWriter("report.txt", true);  // append mode
            fw.write(message + "\n");
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add two products from Books category
    public List<Product> addTwoBooksToCart() throws InterruptedException {
        driver.findElement(By.linkText("Books")).click();
        Thread.sleep(1500);

        List<WebElement> products = driver.findElements(By.cssSelector(".product-item"));
        List<Product> addedProducts = new ArrayList<>();
        Random rand = new Random();

        // Shuffle indexes to randomly pick 2 different products
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) indexes.add(i);
        java.util.Collections.shuffle(indexes);

        int addedCount = 0;

        for (int idx : indexes) {
            if (addedCount == 2) break;

            WebElement product = products.get(idx);

            String name = "Unknown Product";
            String price = "0.0";
            String url = "";

            try {
                WebElement nameElement = product.findElement(By.cssSelector("h2.product-title a"));
                name = nameElement.getText().trim();
                url = nameElement.getAttribute("href").trim();
            } catch (Exception ignored) {}

            try {
                WebElement addBtn = product.findElement(By.cssSelector("input[value='Add to cart']"));

                // Go to product page
                product.findElement(By.cssSelector("h2.product-title a")).click();
                Thread.sleep(1500);

                // Capture price from product page
                WebElement priceElem = driver.findElement(By.cssSelector(".product-price"));
                price = priceElem.getText().trim().replaceAll("[^0-9.]", "");

                // Final Add to Cart
                driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
                Thread.sleep(1500);

                addedProducts.add(new Product(name, price, url));
                addedCount++;

                // Go back to Books page to pick another product
                driver.navigate().back();
                Thread.sleep(1500);
                products = driver.findElements(By.cssSelector(".product-item")); // refresh list

            } catch (Exception e) {
                writeReport("Skipped: Add to Cart Not Available - " + name);
                driver.navigate().back();
                Thread.sleep(1500);
                products = driver.findElements(By.cssSelector(".product-item"));
                continue;
            }
        }

        return addedProducts;
    }

}
