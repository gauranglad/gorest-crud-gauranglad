package com.gorest.crud.automation.cucumber;

import com.gorest.crud.automation.testbase.TestBase;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Created by Jay
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/feature/",
        tags = "@sanity"
)
public class CucumberRunner extends TestBase {

}
