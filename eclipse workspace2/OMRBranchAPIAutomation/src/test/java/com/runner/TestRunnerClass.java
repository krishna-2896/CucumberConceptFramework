package com.runner;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.base.BaseClass;
import com.reports.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;
/**
 * Description Used to run all classes scenerioes
 * @author Krishna
 * 27/09/2022
 */

@RunWith(Cucumber.class)
@CucumberOptions(snippets =SnippetType.CAMELCASE,dryRun=false,stepNotifications = true
,monochrome=true,plugin = {"pretty","json:target//output.json"},glue="com.stepdefinition",features="src\\test\\resources\\Features")


public class TestRunnerClass extends BaseClass {
	/**
	 * Description Used to maintain the JVM Report generation codes
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @27/09/2022
	 */
	@AfterClass
	public static void after() throws FileNotFoundException, IOException {
		Reporting.generateJvmReport(System.getProperty("user.dir")+getPropertyFileValue("jsonPath") );
	}


}
