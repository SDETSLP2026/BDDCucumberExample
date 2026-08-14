package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(

        features = "src/test/resources/featuresToBeRunParallel",
        glue = {"stepDefs","hooks"},
        //tags = "@smoke"
        //tags = "@smoke and @UI"
        //tags = "@smoke or @UI"
        //tags = "not @UI"
        //tags = "@FirstTestCase",
        tags = "@chrome",

        //plugin = "pretty",
        //monochrome = true
        plugin ="html:target/cucumber-reports/index.html"
        //plugin = "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"

)

public class UITestRunner {
}
