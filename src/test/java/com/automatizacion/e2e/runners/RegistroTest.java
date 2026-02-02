package com.automatizacion.e2e.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/registro.feature",
        glue = "com.automatizacion.e2e.stepDefinitions",
        plugin = {"pretty"}
)
public class RegistroRunner { }
