package com.bonbo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/bonosregalo.feature",
        glue = "com/bonbo/stepDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
        //tags = "@bonoRegalo"
)

public class BonboniteRunner {
}
