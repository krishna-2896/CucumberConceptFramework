package com.stepdefinition;

import org.junit.Assert;

import io.cucumber.java.en.When;
/**
 * @Description Used to maintain the feature file common steps methods
 * @author Krishna
 * @27/09/2022
 */

public class CommonSteps {
	/**
	 * @Description Used to maintain the status code valiadtion step
	 * @param expStatusCode
	 */
	@When("User verify the status code is {int}")
	public void user_verify_the_status_code_is(int expStatusCode) {
		
		HookClass.sc.log("verify status code"+"expected value: "+expStatusCode + " actual value:"+TC1_LoginStep.globalDatas.getStatusCode());
		Assert.assertEquals( "verify status code", expStatusCode,TC1_LoginStep.globalDatas.getStatusCode());



	}

}
