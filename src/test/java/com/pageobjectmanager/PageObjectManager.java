package com.pageobjectmanager;

import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.ProfileUpdate;
import com.pageobjectmodel.ResumeUpload;
import com.utility.FileReadManager;

public class PageObjectManager {
    private static PageObjectManager pageObjectManager;
    private static FileReadManager fileReadManager;
    private static LoginPage loginPage;
    private static ProfileUpdate profileUpdate;
    private static ResumeUpload resumeUpload;

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager==null){
            pageObjectManager=new PageObjectManager();
        }
        return pageObjectManager;
    }

    public static FileReadManager getFileReadManager() {
        if(fileReadManager==null){
            fileReadManager=new FileReadManager();
        }
        return fileReadManager;
    }

    public static LoginPage getLoginPage() {
        if(loginPage==null){
            loginPage=new LoginPage();
        }
        return loginPage;
    }
    public static ProfileUpdate getProfileUpdate() {
        if(profileUpdate==null){
            profileUpdate=new ProfileUpdate();
        }
        return profileUpdate;
    }
    public static ResumeUpload getResumeUpload() {
        if(resumeUpload==null){
            resumeUpload=new ResumeUpload();
        }
        return resumeUpload;
    }
}
