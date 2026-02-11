package org.wipro.automation.sd.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
// import org.openqa.selenium.safari.SafariDriver; // Safari works only on macOS
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.wipro.automation.sd.utilities.ReadPropFiles;

public class InitiateBrowser {

    protected WebDriver driver;

    @BeforeMethod
    public void launchBrowser() throws Exception {

        String browser = ReadPropFiles.read_config_data("BrowserName").trim();

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        // else if (browser.equalsIgnoreCase("safari")) {
        //     driver = new SafariDriver(); // only on macOS
        // }
        else {
            throw new RuntimeException("Invalid BrowserName in config.properties: " + browser);
        }

        driver.manage().window().maximize();

        // Correct URL read from config.properties (NOT driver.get("url"))
        driver.get(ReadPropFiles.read_config_data("ApplicationURL").trim());

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Test
    public void sampleTest() {
        // Just to prove browser opens successfully
        System.out.println("Browser opened and URL launched successfully!");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
          driver.quit();
        }
    }
}