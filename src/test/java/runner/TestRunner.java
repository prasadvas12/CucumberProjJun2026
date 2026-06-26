package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src/test/resources/features/IBM_Cuc_Demo1.feature"},
		glue = {"steps"},
		plugin = {"pretty","html:target/report.html"}
		)


public class TestRunner {

}
