package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstAutomation 
{
    @Test
	public void validate_login_func()
	{
    	WebDriver driver = new ChromeDriver(); //Launch Chrome Browser
    	
    	driver.manage().window().maximize();
    	
    	//WebDriver driver = new EdgeDriver(); //Launch Chrome Browser
    	
    	driver.get("https://www.saucedemo.com/");
    	
    	//driver.navigate().to("https://www.facebook.com/");
    	
    	//driver.navigate().back();
    	
    	//driver.navigate().forward();
    	
    	//driver.navigate().refresh();
    	
    	driver.findElement(By.id("user-name")).sendKeys("standard_user");
    	driver.findElement(By.id("password")).sendKeys("secret_sauce");
    	//driver.findElement(By.cssSelector("[type='submit']")).click();
    	
    	//driver.close(); //Close only Current Window
    	//driver.quit(); //Close all the Windows
    	
	}
    
}

//===============================
//8 Types of Locators in Selenium
//===============================

//1. ID Locator (Most Preferred)
//driver.findElement(By.id("username"));
//Pros: Fast, Unique
//Cons: Not always available

//2. Name Locator
//driver.findElement(By.name("email"));
//Pros: Simple to use
//Cons: Can be duplicated on page

//3. ClassName Locator
//driver.findElement(By.className("login-btn"));
//Cons: Fails if element has multiple classes

//4. TagName Locator
//driver.findElement(By.tagName("button"));
//Used when handling multiple elements like lists or tables

//5. LinkText Locator
//driver.findElement(By.linkText("Forgot password?"));
//Works only for <a> (anchor) tags

//6. PartialLinkText Locator
//driver.findElement(By.partialLinkText("Forgot"));
//Flexible but risky if text changes

//7. XPath Locator (Most Powerful)
//driver.findElement(By.xpath("//button[contains(text(),'Facebook')]"));
//Handles complex and dynamic elements
//Slower if poorly written

//8. CSS Selector Locator (Fast & Powerful)
//driver.findElement(By.cssSelector("button._acan._acap"));
//Faster than XPath
//Preferred in automation frameworks