package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="C://Users//HOME//eclipse-workspace//Seleniumcucumber//src//test//java//feature//demo.feature",
				glue="stepDefinitions",publish=true)
public class testDemoTestNG extends AbstractTestNGCucumberTests
{

}
