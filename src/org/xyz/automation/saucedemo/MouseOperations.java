package org.xyz.automation.saucedemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MouseOperations 
{

	
	public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        // 1) Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // 2) Login (wait + type + click)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login-button"))
        );

        actions.moveToElement(loginBtn).click().perform();

        // 3) Wait for products to load
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        List<WebElement> productNames = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector(".inventory_item_name"), 2)
        );

        // 4) Pick 3rd product (index 2)
        WebElement thirdProduct = productNames.get(2);

        // 5) Mouse operations: hover + click
        actions.moveToElement(thirdProduct).pause(Duration.ofMillis(300)).click().perform();

        // Optional validation: product page opened (item.html)
        wait.until(ExpectedConditions.urlContains("inventory-item.html"));

        // driver.quit();
    }
}

