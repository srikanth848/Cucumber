package testRunner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

// Test Runner Class
// This class is used to run the Cucumber tests
// It specifies the location of feature files and step definitions


@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features") // Use this to specify the feature file directory
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "stepDefinitions" // Your step definitions package
)
@ConfigurationParameter(
    key = "cucumber.plugin",
    value = "pretty, html:target/cucumber-reports/report.html" // Reporting plugins
)
public class TestRunner {

}
