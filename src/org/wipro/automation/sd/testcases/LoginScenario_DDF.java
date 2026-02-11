package org.wipro.automation.sd.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.testng.annotations.Test;
import org.wipro.automation.sd.base.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage_PF;
import org.wipro.automation.sd.testdata.DDF_TestData;

public class LoginScenario_DDF extends InitiateBrowser
{
    private By driver;

	@Test(dataProvider = "login", dataProviderClass = DDF_TestData.class)
    public void tc01_valid_credentail_login_page(String username, String password) throws Exception
    {
        driver = null;
		LoginPage_PF login = new LoginPage_PF(driver);

        login.enter_username_textbox(username);
        login.enter_password_textbox(password);
        login.click_login_button();

        if (driver.findElement((SearchContext) By.cssSelector("[data-test='error']")).isDisplayed())
        {
            System.out.println("login failed");
        }
        else
        {
            System.out.println("login successfully");
        }
    }
}
