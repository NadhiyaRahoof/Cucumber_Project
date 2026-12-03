package com.stepdefinition;

import com.interfaceelements.ResumeUploadInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.base.Base_Class;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.awt.*;


public class NaukriStepDefinition extends Base_Class {

    @Given("User is on Naukri login page")
    public void user_is_on_naukri_login_page() {
        String browser = PageObjectManager.getFileReadManager().getProperty("browser");
        String url = PageObjectManager.getFileReadManager().getProperty("url");
        launchBrowser(browser);
        launchUrl(url);
    }
    @When("User must enters valid username {string} in the username field")
    public void user_must_enters_valid_username_in_the_username_field(String username) {
        PageObjectManager.getPageObjectManager().getLoginPage().getUserName(username);
    }
    @When("User must enters valid password {string} in the password field")
    public void user_must_enters_valid_password_in_the_password_field(String pass) {
        PageObjectManager.getPageObjectManager().getLoginPage().getPassword(pass);

    }
    @When("User must clicks on the login button")
    public void user_must_clicks_on_the_login_button() {
        PageObjectManager.getPageObjectManager().getLoginPage().getSignin();
    }
    @Then("User should be navigated to the  home page {string}")
    public void user_should_be_navigated_to_the_home_page(String title) {
        PageObjectManager.getPageObjectManager().getLoginPage().getTitle(title);

    }

    @Given("User is on Naukri profile update page")
    public void user_is_on_naukri_profile_update_page() {

    }

    @When("User must clicks on the profile update button")
    public void user_must_clicks_on_the_profile_update_button() {
        PageObjectManager.getPageObjectManager().getProfileUpdate().getCompleteProfile();

    }
    @Then("User should be navigated to the profile update page {string}")
    public void user_should_be_navigated_to_the_profile_update_page(String string) {

    }
    @When("User must click upload resume button in the quick link section")
    public void user_must_click_upload_resume_button_in_the_quick_link_section() {
        PageObjectManager.getPageObjectManager().getResumeUpload().getQuickLinkUploadResume();

    }
    @When("User must upload the resume from the local system")
    public void user_must_upload_the_resume_from_the_local_system() throws AWTException {
        PageObjectManager.getPageObjectManager().getResumeUpload().uploadResume(ResumeUploadInterfaceElements.filePath);

    }
    @Then("user should be able to upload the resume successfully")
    public void user_should_be_able_to_upload_the_resume_successfully() {

    }
    @Given("User is on Naukri home page")
    public void user_is_on_naukri_home_page() {

    }
    @When("User must scroll down to the employment details section")
    public void user_must_scroll_down_to_the_employment_details_section() {

    }
    @When("User must click on the add employment details button")
    public void user_must_click_on_the_add_employment_details_button() {

    }
    @When("User must enter the employment details in the respective fields")
    public void user_must_enter_the_employment_details_in_the_respective_fields() {

    }
    @Then("User should be able to add the employment details successfully")
    public void user_should_be_able_to_add_the_employment_details_successfully() {

    }


}





