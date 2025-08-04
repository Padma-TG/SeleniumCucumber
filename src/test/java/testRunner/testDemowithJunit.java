package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features ="C:\\Users\\HOME\\eclipse-workspace\\Seleniumcucumber\\src\\test\\java\\feature\\demo.feature",
					glue="stepDefinitions",publish=true,plugin = {
					        "pretty",
					        "html:target/cucumber-reports/report.html", // ✅ saves report here
					        "json:target/cucumber-reports/report.json"
					    })

	


public class testDemowithJunit {

}
