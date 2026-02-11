package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.Capabilities;

import java.util.List;

public class FetchinformationandVerification {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        // 1) Open Facebook
        driver.get("https://www.facebook.com/");

        // Small wait to allow page to render (for demo purpose)
        Thread.sleep(3000);

        // 2) Fetch Browser Information (Capabilities)
        Capabilities caps = ((RemoteWebDriver) driver).getCapabilities();

        String browserName = caps.getBrowserName();
        String browserVersion = caps.getBrowserVersion();
        String platformName = String.valueOf(caps.getCapability(CapabilityType.PLATFORM_NAME));

        System.out.println("===== BROWSER INFO =====");
        System.out.println("Browser Name    : " + browserName);
        System.out.println("Browser Version : " + browserVersion);
        System.out.println("Platform        : " + platformName);

        // 3) Fetch ALL elements on the page
        List<WebElement> allElements = driver.findElements(By.xpath("//*"));

        System.out.println("\n===== PAGE ELEMENTS INFO =====");
        System.out.println("Total elements found: " + allElements.size());

        int count = 0;

        for (WebElement el : allElements) {
            count++;

            String tag = el.getTagName();
            String id = el.getAttribute("id");
            String cls = el.getAttribute("class");
            String name = el.getAttribute("name");
            String type = el.getAttribute("type");
            String href = el.getAttribute("href");
            String text = el.getText();

            // Keep output readable (avoid printing huge blank lines)
            text = (text != null) ? text.trim() : "";
            if (text.length() > 60) {
                text = text.substring(0, 60) + "...";
            }

            boolean displayed = false;
            boolean enabled = false;

            // Some elements can throw errors when checking displayed/enabled
            try {
                displayed = el.isDisplayed();
                enabled = el.isEnabled();
            } catch (Exception ignored) {}

            System.out.println("\n--- Element #" + count + " ---");
            System.out.println("Tag       : " + tag);
            System.out.println("Id        : " + id);
            System.out.println("Class     : " + cls);
            System.out.println("Name      : " + name);
            System.out.println("Type      : " + type);
            System.out.println("Href      : " + href);
            System.out.println("Text      : " + text);
            System.out.println("Displayed : " + displayed);
            System.out.println("Enabled   : " + enabled);
        }

        // 4) Quit safely
        //driver.quit();
    }
}