package org.xyz.automation.saucedemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

public class KeyboardOperations 
{

	public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // 1️⃣ Open Sauce Demo
        driver.get("https://www.saucedemo.com/");

        Actions actions = new Actions(driver);

        // 2️⃣ Login using keyboard actions
        actions.sendKeys(driver.findElement(By.id("user-name")), "standard_user")
               .sendKeys(Keys.TAB)
               .sendKeys("secret_sauce")
               .sendKeys(Keys.ENTER)
               .perform();

        // 3️⃣ Navigate to 3rd product using TAB key
        // Focus starts from top-left element on inventory page
        // TAB count may vary slightly by browser, but logic is the same

        for (int i = 0; i < 6; i++) {   // TAB until 3rd product
            actions.sendKeys(Keys.TAB).perform();
        }

        // 4️⃣ Open the 3rd product using ENTER
        actions.sendKeys(Keys.ENTER).perform();
    }
}


