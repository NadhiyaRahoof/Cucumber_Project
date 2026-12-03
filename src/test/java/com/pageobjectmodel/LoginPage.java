package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {

    @FindBy(id =username_id )
    private static WebElement userName;
    @FindBy(id =password_id )
    private static WebElement password;
    @FindBy(xpath = signin_xpath)
    private static WebElement signin;
    @FindBy(xpath = title_xpath)
    private static WebElement title;

    public LoginPage() {
        PageFactory.initElements(driver,this);
    }



    public static void getUserName(String username) {
        implicitWaitMethods(3000);
        passInput(userName,username);
    }

    public static void getPassword(String pass) {
        passInput(password,pass);

    }

    public static void getSignin() {
        clickOnElement(signin);

    }

    public static void getTitle(String home) {
        implicitWaitMethods(2000);
        validateAttribute(title,"title",home);
    }
}
