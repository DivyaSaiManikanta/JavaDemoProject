package org.facebooklogin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FacebookLoginTest 
{

	WebDriver driver;
    WebDriverWait wait;
    
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void loginWithFacebook() {

        // Locate username/email field
        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("email"))
        );

        // Clear existing text (IMPORTANT)
        emailField.clear();
        emailField.sendKeys("divyasaimanikanta007@gmail.com");

        // Locate password field
        WebElement passwordField = driver.findElement(By.id("pass"));
        passwordField.clear();
        passwordField.sendKeys("@ManiKanta03012001");

        // Click Login button
        driver.findElement(By.name("login")).click();
    }

    //@AfterTest
    //public void tearDown() {
    //driver.quit();
    
    }


	

