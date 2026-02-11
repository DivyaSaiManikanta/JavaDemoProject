package org.wipro.automation.sd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.wipro.automation.sd.utilities.ReadPropFiles;

public class LoginPage
{
    WebDriver driver;

    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void enter_username_textbox(String uname) throws Exception
    {
        driver.findElement(By.id(ReadPropFiles.read_element_data("login_username_id")))
              .sendKeys(uname);
    }

    public void enter_password_textbox(String pass) throws Exception
    {
        driver.findElement(By.name(ReadPropFiles.read_element_data("login_password_name")))
              .sendKeys(pass);
    }

    public void click_login_button() throws Exception
    {
        driver.findElement(By.cssSelector(ReadPropFiles.read_element_data("login_loginbtn_css")))
              .click();
    }
}
