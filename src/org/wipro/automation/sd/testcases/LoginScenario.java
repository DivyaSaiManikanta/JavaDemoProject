package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;

import org.wipro.automation.sd.base.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;

public class LoginScenario extends InitiateBrowser
{
    // driver global

    @Test
    public void tc01_valid_credential_login_page() throws Exception
    {
        LoginPage login = new LoginPage(driver);

        login.enter_username_textbox("standard_user");
        login.enter_password_textbox("secret_sauce");
        login.click_login_button();
    }
}
