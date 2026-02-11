package org.wipro.automation.sd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_PF 
{
    WebDriver driver;

    public LoginPage_PF(By driver2)
    {
        this.driver = (WebDriver) driver2;
        PageFactory.initElements((SearchContext) driver2, this);
    }

    @FindBy(id = "user-name")
    WebElement username_textbox;

    @FindBy(name = "password")
    WebElement password_textbox;

    @FindBy(css = "[type='submit']")
    WebElement click_login;

    public void enter_username_textbox(String uname) throws Exception
    {
        username_textbox.sendKeys(uname);
    }

    public void enter_password_textbox(String pass) throws Exception
    {
        password_textbox.sendKeys(pass);
    }

    public void click_login_button() throws Exception
    {
        click_login.click();
    }
}
