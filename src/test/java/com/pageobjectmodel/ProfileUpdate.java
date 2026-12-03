package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.ProfileUpdateInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProfileUpdate extends Base_Class implements ProfileUpdateInterfaceElements {

    @FindBy(xpath = completeProfile_xpath)
    private static WebElement completeProfile;



    @FindBy(xpath = profileTitle_xpath)
    private static WebElement profileTitle;

    public ProfileUpdate() {
        PageFactory.initElements(driver, this);
    }

    public static void getCompleteProfile() {
        clickOnElement(completeProfile);

    }
    public static void getProfileTitle() {
        implicitWaitMethods(2000);
        validateAttribute(profileTitle,"title","Diya");
    }

}

