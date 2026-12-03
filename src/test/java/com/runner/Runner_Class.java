package com.runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features =".\\src\\test\\resources\\Feature\\Naukri.feature",
        glue = {"com.stepdefinition","com.hooks"},
        monochrome = true,
        publish = true,
        dryRun = false,
        tags="@smoke",
        plugin={"html:Reports/Naukri.html",
        "json:Reports/Naukri.json",
        "pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)


public class Runner_Class  {



}
