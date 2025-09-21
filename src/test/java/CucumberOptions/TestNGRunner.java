package CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features", dryRun=true,
glue="stepDefinitions", monochrome=true, tags="@smoke or @RegressionTest",
plugin = {"pretty", "html:target/cucumber.html","json:target/cucumbers.json"})


public class TestNGRunner extends AbstractTestNGCucumberTests{

}
	