package Runner2;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/resources/feature/Login.feature", 
glue = {"stepDefinition3"},

tags = " @smoke ",
dryRun = true,
monochrome = true,
plugin = {
		
		"pretty",
		"html:target/cucumber-report.html",
		
        "json:target/cucumber.json"
    }
)
public class TestRunner extends AbstractTestNGCucumberTests {
	
}
		
		
		
		
		








