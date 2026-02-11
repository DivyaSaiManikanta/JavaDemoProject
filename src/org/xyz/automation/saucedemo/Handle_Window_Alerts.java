package org.xyz.automation.saucedemo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.*;

public class Handle_Window_Alerts 



{
    public static void main(String[] args) {

        // -----------------------------
        // 1) Create WebDriver instance
        // -----------------------------
        WebDriver driver = new ChromeDriver();

        // -----------------------------
        // 2) Explicit wait (best practice)
        // -----------------------------
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // -----------------------------
        // 3) JavaScript executor
        //    - used to create alert
        //    - used to open new tabs
        // -----------------------------
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // ============================================
            // STEP A: Launch SauceDemo and maximize window
            // ============================================
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");

            // =====================================================
            // STEP B: Create an alert at the beginning (custom alert)
            // SauceDemo doesn't show a popup normally,
            // so we create it using JavaScript for practice/demo.
            // =====================================================
            js.executeScript("alert('Valid Login -> Username: sandard_user | Password: secret_sauce');");

            // =====================================================
            // STEP C: Handle the alert (wait until it appears)
            // =====================================================
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert Text: " + alert.getText());
            alert.accept(); // Click OK on the alert

            // ============================================
            // STEP D: Login to SauceDemo
            // ============================================
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // ============================================
            // STEP E: Wait until inventory page is loaded
            // ============================================
            wait.until(ExpectedConditions.urlContains("inventory.html"));

            // =====================================================
            // STEP F: Store parent window handle (main inventory tab)
            // This is VERY IMPORTANT because:
            // - We open new tabs
            // - We must switch back to the main tab after each product
            // =====================================================
            String parentWindow = driver.getWindowHandle();

            // =====================================================
            // STEP G: Find all product title links on inventory page
            // Why List<WebElement>?
            // - because there are multiple product elements on the page
            // =====================================================
            List<WebElement> productLinks = driver.findElements(
                    By.cssSelector("a[id^='item_'][id$='_title_link']")
            );

            System.out.println("Total products found: " + productLinks.size());

            // =====================================================
            // STEP H: Iterate each product ONE BY ONE
            // Flow:
            // 1) Get product URL
            // 2) Open URL in NEW TAB
            // 3) Use Set<String> to get window handles
            // 4) Switch to NEW TAB
            // 5) Read product ID from URL
            // 6) Close tab
            // 7) Switch back to parent
            // =====================================================
            for (int i = 0; i < productLinks.size(); i++) {

                // ---------------------------------------------------
                // Re-locate elements each loop to avoid StaleElementReferenceException
                // (common real-world Selenium stability technique)
                // ---------------------------------------------------
                List<WebElement> freshProductLinks = driver.findElements(
                        By.cssSelector("a[id^='item_'][id$='_title_link']")
                );

                // ---------------------------------------------------
                // Get product name (for logging) and URL (for opening in new tab)
                // ---------------------------------------------------
                String productName = freshProductLinks.get(i).getText();
                String productUrl = freshProductLinks.get(i).getAttribute("href");

                System.out.println("\n===============================");
                System.out.println("Opening product #" + (i + 1) + ": " + productName);
                System.out.println("Product URL: " + productUrl);

                // ---------------------------------------------------
                // Open this product in a NEW TAB
                // window.open(url, '_blank') opens a new tab in most browsers
                // ---------------------------------------------------
                js.executeScript("window.open(arguments[0], '_blank');", productUrl);

                // =====================================================
                // IMPORTANT: THIS IS WHERE SET IS USED
                // Selenium returns window handles as a Set because:
                // - handles are unique
                // - order is not guaranteed
                // =====================================================
                Set<String> allWindows = driver.getWindowHandles();

                // ---------------------------------------------------
                // Switch from parent window to the newly opened child window
                // We loop over Set and find the handle that is NOT parentWindow
                // ---------------------------------------------------
                String childWindow = null;
                for (String win : allWindows) {
                    if (!win.equals(parentWindow)) {
                        childWindow = win;
                        break;
                    }
                }

                // Safety check (in case tab didn't open for some reason)
                if (childWindow == null) {
                    System.out.println("Child tab did not open. Skipping product: " + productName);
                    continue;
                }

                // ---------------------------------------------------
                // Switch to child tab
                // ---------------------------------------------------
                driver.switchTo().window(childWindow);

                // ---------------------------------------------------
                // Wait until product detail page is loaded
                // ---------------------------------------------------
                wait.until(ExpectedConditions.urlContains("inventory-item.html"));

                // ---------------------------------------------------
                // Extract product ID from URL
                // Example URL: https://www.saucedemo.com/inventory-item.html?id=4
                // We want "4"
                // ---------------------------------------------------
                String currentUrl = driver.getCurrentUrl();
                String productId = extractQueryParam(currentUrl, "id");

                // ---------------------------------------------------
                // Get product title from details page (optional check)
                // ---------------------------------------------------
                String detailsTitle = driver.findElement(By.cssSelector(".inventory_details_name")).getText();

                System.out.println("Details Page Title: " + detailsTitle);
                System.out.println("Extracted Product ID: " + productId);

                // ---------------------------------------------------
                // Close child tab after capturing info
                // ---------------------------------------------------
                driver.close();

                // ---------------------------------------------------
                // Switch back to parent inventory tab
                // ---------------------------------------------------
                driver.switchTo().window(parentWindow);

                // Optional wait to ensure inventory is ready again
                wait.until(ExpectedConditions.urlContains("inventory.html"));
            }

            System.out.println("\n✅ Completed browsing all products one-by-one in new tabs.");

        } finally {
            // ============================================
            // Quit the driver (always in finally)
            // ============================================
            driver.quit();
        }
    }

    // =====================================================
    // Helper method: Extract query parameter from URL
    // Example: inventory-item.html?id=4 -> returns "4" for key "id"
    // =====================================================
    private static String extractQueryParam(String url, String key) {
        try {
            String query = new URL(url).getQuery(); // e.g., "id=4"
            if (query == null) return null;

            // Support multiple query params in future (id=4&x=y)
            for (String pair : query.split("&")) {
                String[] parts = pair.split("=");
                if (parts.length == 2 && parts[0].equals(key)) {
                    return parts[1];
                }
            }
        } catch (Exception e) {
            // If URL parsing fails, return null
            return null;
        }
        return null;
    }
}