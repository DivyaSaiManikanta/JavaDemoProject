package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Screenshot_Loginpage {

	public static void main(String[] args) throws Exception {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        // Step 1: Open Sauce Demo
        driver.get("https://www.saucedemo.com/");

        // Step 2: Valid Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Step 3: Logout
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(2000); // wait for menu
        driver.findElement(By.id("logout_sidebar_link")).click();

        // Step 4: Invalid Login
        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        // Step 5: Capture Screenshot of Failed Login
        captureScreenshot(driver, "Invalid_Login");

        // Step 6: Close browser
        driver.quit();
    }

    // Screenshot utility method
    public static void captureScreenshot(WebDriver driver, String testName) throws Exception {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File destination = new File("screenshots/" + testName + "_" + timestamp + ".png");

        FileUtils.copyFile(source, destination);
    }
}
