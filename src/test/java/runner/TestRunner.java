package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
		
tags="@tag1",		
features = "src/test/resources/features",
glue = {"stepDefinitions","hooks"},
plugin = {"pretty"},
monochrome = true
)

public class TestRunner {

}