package com.stepdefinition;


import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.global.GlobalDatas;
import com.pojo.Login_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
/**
 * @Description Used to maintain the feature file login step scenario
 * @author Krishna
 * @27/09/2022
 */

public class TC1_LoginStep extends BaseClass {


	Response response;
	static GlobalDatas globalDatas=new GlobalDatas();
	/**
	 * @Description Used to maintain the add header step
	 */
	@Given("User add header")
	public void user_add_header() {
		addHeader("accept", "application/json");

	}
	/**
	 * @Description Used to maintain the basic authentication for login step
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	@When("User add basic authentication for login")
	public void user_add_basic_authentication_for_login() throws FileNotFoundException, IOException {
		basicAuth(getPropertyFileValue("username"), getPropertyFileValue("password"));

	}
	/**
	 * @Description Used to send the request type and login endpoint step
	 * @param type
	 */
	@When("User send {string} request for login endpoint")
	public void user_send_request_for_login_endpoint(String type) {
		response  = requestType(type, Endpoints.POSTMANBASICAUTHLOGIN);
		int statusCode = getStatusCode(response);
		globalDatas.setStatusCode(statusCode);

	}
	/**
	 * @Description Used to maintain the feature file first_name valiadtion step
	 * @param expFirstName
	 */
	@Then("User verify the login response body firstname present as {string} and get the logtoken saved")
	public void user_verify_the_login_response_body_firstname_present_as_and_get_the_logtoken_saved(String expFirstName) {
		Login_Output_Pojo login_Output_Pojo = response.as(Login_Output_Pojo.class);
		String first_name = login_Output_Pojo.getData().getFirst_name();
		
		HookClass.sc.log("Verify firstname in login endpoint"+"expected value: "+expFirstName + " actual value:"+first_name);
		Assert.assertEquals("Verify firstname in login endpoint", expFirstName, first_name);
		String logtoken = login_Output_Pojo.getData().getLogtoken();
		globalDatas.setLogtoken(logtoken);

	}







}
