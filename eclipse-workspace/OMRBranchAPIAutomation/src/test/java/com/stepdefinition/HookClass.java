package com.stepdefinition;

import com.base.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
/**
 * @Description Used to execute the HookClass
 * @author Krishna
 * 27/09/2022
 */
public class HookClass extends BaseClass{
	
	static Scenario sc;
	/**
	 * @Description Used to run the before scenario
	 * @param scenario
	 */
	@Before
	public void beforeScenario(Scenario scenario) {
		sc=scenario;

	}
	/**
	 * @Description Used to run the after scenario
	 * @param scenario
	 */
	@After
	public void afterScenario(Scenario scenario) {
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		scenario.log(resBodyAsPrettyString);
		
	}

}
