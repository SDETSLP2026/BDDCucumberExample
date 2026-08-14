package runner;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.testng.ITestContext;
import org.testng.annotations.*;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/featuresToBeRunParallel",
        glue = {"stepDefs","hooks"},
        tags = "@testNG",
        plugin = "html:target/cucumber-reports/index.html"
)

public class UITestNGRunner extends AbstractTestNGCucumberTests {

    @DataProvider(parallel = true)
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before execution of the suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After execution of the suite");
    }

    @BeforeClass
    public void beforeClass(ITestContext context){
        System.out.println("Before class");
//        context.getCurrentXmlTest().getSuite().setDataProviderThreadCount(2);
    }

    @AfterClass
    public void afterClass(){
        System.out.println("After class");
    }
}
