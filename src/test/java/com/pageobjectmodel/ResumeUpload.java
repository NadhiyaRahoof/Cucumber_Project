package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.ResumeUploadInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;

public class ResumeUpload extends Base_Class implements ResumeUploadInterfaceElements {
    @FindBy(xpath = quickLinkUploadResume_xpath)
    private static WebElement quickLinkUploadResume;


    public ResumeUpload() {
        PageFactory.initElements(driver, this);
    }

    public static void getQuickLinkUploadResume() {

//        System.out.println("element count:"+ quickLinkUploadResume.getSize());
//        System.out.println("element displayed:"+ quickLinkUploadResume.isDisplayed());
//        System.out.println("element enabled:"+ quickLinkUploadResume.isEnabled());


        clickOnElement(quickLinkUploadResume);
    }

    public static void uploadResume(String filePath) throws AWTException {
        implicitWaitMethods(2000);
        fileUpload(filePath);

    }
}



