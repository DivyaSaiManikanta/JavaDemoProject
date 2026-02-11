package org.xyz.automation.saucedemo;

// Import Selenium classes
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

// Import TestNG annotations
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Import Java utilities
import java.util.List;
import java.time.Duration;

public class WebElementListExample {

    // Class-level WebDriver (IMPORTANT)
    // This allows all methods (@Test, @AfterMethod) to access the same driver
    private WebDriver driver;

    // This method runs BEFORE every @Test method
    @BeforeMethod
    public void setUp() {

        // Launch Edge browser
        driver = new EdgeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Apply implicit wait (good practice)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Test method
    @Test
    public void webElementListTest() throws Exception {

        // Navigate to SauceDemo application
        driver.get("https://www.saucedemo.com/");

        // Login using valid credentials
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("[type='submit']")).click();

        // Capture all product name elements
        // findElements() returns List<WebElement>
        List<WebElement> productList =
                driver.findElements(By.className("inventory_item_name"));

        // Print total number of products
        System.out.println("Total products: " + productList.size());

        // Iterate through WebElement list and print product names
        for (WebElement product : productList) {
            System.out.println(product.getText());
        }

        // Click a particular product safely
        // Example: clicking first product (index 0)
        if (productList.size() > 0) {
            productList.get(5).click();
        }

        // Wait for 5 seconds to observe product details page
        Thread.sleep(5000);
    }

    // This method runs AFTER every @Test method
    @AfterMethod
    public void tearDown() {

        // Safe quit to close browser and end WebDriver session
        if (driver != null) {
            driver.quit();
        }
    }
}