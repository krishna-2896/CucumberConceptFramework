package com.stepdefinition;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.pojo.ChangeProfilePic_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
/**
 * @Description Used to maintain the feature file change profile pic step scenario
 * @author Krishna
 * 27/09/2022
 */


public class TC3_ChangeProfilePicStep extends BaseClass {
	Response response;
	/**
	 * @Description Used to maintain the add header and bearer authorization for
	 *              accessing change profile pic endpoint step
	 */

	@Given("User add headers and bearer authorization for accessing change profile pic endpoint")
	public void user_add_headers_and_bearer_authorization_for_accessing_change_profile_pic_endpoint() {
		List<Header> h = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC1_LoginStep.globalDatas.getLogtoken());
		Header h3 = new Header("Content-Type", "multipart/form-data");

		h.add(h1);
		h.add(h2);
		h.add(h3);

		Headers headers = new Headers(h);
		addHeaders(headers);

	}
	/**
	 * @Description Used to maintain the form data to change profile pic step
	 * @param profilePicFormData
	 * @throws FileNotFoundException
	 * @throws IOException
	 */

	@When("User should add multipart to change the {string}")
	public void user_should_add_multipart_to_change_the(String profilePicFormData) throws FileNotFoundException, IOException {
		formData(profilePicFormData, new File(System.getProperty("user.dir")+getPropertyFileValue("profilePicUpdate")));



	}
	/**
	 * @Description Used to send the request type for change profile pic endpoint step
	 * @param type
	 */
	@When("User send {string} request for change profilepic endpoint")
	public void user_send_request_for_change_profilepic_endpoint(String type) {
		//response = requestType(type, Endpoints.CHANGEPROFILEPIC);
        response = requestType(type, Endpoints.CHANGEPROFILEPIC);

		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatusCode(statusCode);


	}
	/**
	 * @Description Used to maintain the change profile pic success message validation step
	 * @param expChangeProfilePicSuccesMsg
	 */
	@Then("User verify the change profilepic response message matches as {string}")
	public void user_verify_the_change_profilepic_response_message_matches_as(String expChangeProfilePicSuccesMsg) {
		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo = response.as(ChangeProfilePic_Output_Pojo.class);
		String message = changeProfilePic_Output_Pojo.getMessage();
		
		HookClass.sc.log("Verify Profile updated Success Message"+"expected value: "+expChangeProfilePicSuccesMsg + " actual value:"+message);
		Assert.assertEquals("Verify Profile updated Success Message", expChangeProfilePicSuccesMsg, message);




	}




}
