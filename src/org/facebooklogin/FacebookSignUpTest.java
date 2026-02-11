package org.facebooklogin;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FacebookSignUpTest 
{

	 WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://www.facebook.com/");
	    }

	    @Test
	    public void facebookSignUp() throws InterruptedException {

	        // Click "Create new account"
	        driver.findElement(By.linkText("Create new account")).click();
	        Thread.sleep(2000); // small wait for sign-up modal

	        // Enter Firstname and Lastname
	        driver.findElement(By.name("firstname")).sendKeys("John");
	        driver.findElement(By.name("lastname")).sendKeys("Tester");

	        // Enter Mobile/Email and Password
	        driver.findElement(By.name("reg_email__")).sendKeys("divyasaimanikanta007@gmail.com");
	        driver.findElement(By.name("reg_passwd__")).sendKeys("Test@12345");

	        // ----------- DROPDOWNS (Select Class) -----------
	        Select day = new Select(driver.findElement(By.id("day")));
	        day.selectByVisibleText("27");

	        Select month = new Select(driver.findElement(By.id("month")));
	        month.selectByVisibleText("Jan");

	        Select year = new Select(driver.findElement(By.id("year")));
	        year.selectByVisibleText("2001");

	        // ----------- LISTS (Gender Radio Buttons) -----------
	        // Gender options are usually: Female, Male, Custom
	        List<WebElement> genderOptions = driver.findElements(By.name("sex"));

	        // 1 = Female, 2 = Male, -1 = Custom (commonly, but can vary)
	        // Safer approach: click based on value attribute
	        for (WebElement option : genderOptions) {
	            String value = option.getAttribute("value");
	            if (value != null && value.equals("2")) { // select Male (often value=2)
	                option.click();
	                break;
	            }
	        }

	        // Click Sign Up button
	        driver.findElement(By.name("websubmit")).click();

	        // Optional wait to observe
	        Thread.sleep(3000);
	    }

	    //@AfterMethod
	    //public void tearDown() {
	        //if (driver != null) {
	            //driver.quit();
	        }
	    

