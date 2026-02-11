package org.xyz.automation.saucedemo;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsSelenium 


{

	public static void main(String[] args) {
		


        // Launch Edge browser
        WebDriver driver = new ChromeDriver();
        
       // Add Implicit Wait here
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Page Load Timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

        // Open Sauce Demo website
        driver.get("https://www.saucedemo.com/");

        // 4Enter Username
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Enter Password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Click Login button
        driver.findElement(By.id("login-button"))
              .click();
        
        
        // Explicit Wait for browser alert
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        // Accept the popup (click OK)
        alert.accept();
    }

	
}
