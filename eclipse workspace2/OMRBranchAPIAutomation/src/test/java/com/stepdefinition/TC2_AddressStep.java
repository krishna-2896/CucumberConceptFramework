package com.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.base.BaseClass;
import com.endpoints.Endpoints;
import com.payload.Payload;
import com.pojo.AddUserAddress_Input_Pojo;
import com.pojo.AddUserAddress_Output_Pojo;
import com.pojo.DeleteUserAddress_Input_Pojo;
import com.pojo.DeleteUserAddress_Output_Pojo;
import com.pojo.GetUserAddress_Output_Pojo;
import com.pojo.UpdateUserAddress_Input_Pojo;
import com.pojo.UpdateUserAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
/**
 * @Description Used to maintain the feature file address step scenarios
 * @author Krishna
 * @27/09/2022
 */

public class TC2_AddressStep extends BaseClass {

	static String address_id;
	static String logtoken;
	Response response;
	static Payload payload =new Payload();
	/**
	 * @Description Used to maintain the add header and bearer authorization for
	 *             accessing address endpoint step
	 */

	@Given("User add headers and bearer authorization for accessing address endpoints")
	public void user_add_headers_and_bearer_authorization_for_accessing_address_endpoints() {
		logtoken = TC1_LoginStep.globalDatas.getLogtoken();

		List<Header> h = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		h.add(h1);
		h.add(h2);
		h.add(h3);

		Headers headers  = new Headers(h);

		addHeaders(headers);


	}
	/**
	 * @Description Used to maintain the add request body for add new address step
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 */
	@When("User add request body for Add new address {string},{string},{string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_add_request_body_for_add_new_address_and(String first_name, String last_name, String mobile, String apartment,
			String state, String city, String country, String zipcode, String address, String address_type) {

		int stateNum = Integer.parseInt(state);
		int cityNum = Integer.parseInt(city);
		int countryNum = Integer.parseInt(country);

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = payload.addUserAddress(first_name, last_name,
				mobile, apartment, stateNum, cityNum, countryNum, zipcode, address, address_type);
		addBody(addUserAddress_Input_Pojo);

	}
	/**
	 * @Description Used to send the request type and add user address endpoint step
	 * @param type
	 */
	@When("User send {string} request for addUserAddress endpoint")
	public void user_send_request_for_add_user_address_endpoint(String type) {
		response = requestType(type, Endpoints.ADDUSERADDRESS);
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatusCode(statusCode);

	}
	/**
	 * @Description Used to maintain the add user address success msg validation step
	 * @param expAddAddress
	 */

	@Then("User verify the addUserAddress response message matches {string}")
	public void user_verify_the_add_user_address_response_message_matches(String expAddAddress) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		String message = addUserAddress_Output_Pojo.getMessage();
		int id = addUserAddress_Output_Pojo.getAddress_id();
		address_id = String.valueOf(id);
		HookClass.sc.log("Verify add address"+"expected value: "+expAddAddress + " actual value:"+message);
		Assert.assertEquals("Verify add address", expAddAddress, message);
	}
	/**
	 * @Description Used to maintain the add request body for update new address step
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 */
	@When("User add request body for address {string},{string},{string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_add_request_body_for_address_and(String first_name, String last_name, String mobile, String apartment,
			String state, String city, String country, String zipcode, String address, String address_type) {
		int stateNum = Integer.parseInt(state);
		int cityNum = Integer.parseInt(city);
		int countryNum = Integer.parseInt(country);
		UpdateUserAddress_Input_Pojo updateUserAddress = payload.updateUserAddress(address_id, first_name, last_name,
				mobile, apartment, stateNum, cityNum, countryNum, zipcode, address, address_type);
		addBody(updateUserAddress);

	}
	/**
	 * @Description Used to send the request type and update user address endpoint step
	 * @param type
	 */
	@When("User sent {string} request for update existing address")
	public void user_sent_request_for_update_existing_address(String type) {
		response = requestType(type, Endpoints.UPDATEUSERADDRESS);
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatusCode(statusCode);


	}
	/**
	 * @Description Used to maintain the update user address success msg validation step
	 * @param expUpdateAddress
	 */

	@Then("User verify the update existing address response message matches {string}")
	public void user_verify_the_update_existing_address_response_message_matches(String expUpdateAddress) {
		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		String message = updateUserAddress_Output_Pojo.getMessage();
		
		HookClass.sc.log("Verify update address"+"expected value: "+expUpdateAddress + " actual value:"+message);
		Assert.assertEquals("Verify update address", expUpdateAddress, message);


	}
	/**
	 * @Description Used to send the request type and get user address endpoint step
	 * @param type
	 */

	@When("User sent {string} request for Get existing address")
	public void user_sent_request_for_get_existing_address(String type) {
		response = requestType(type, Endpoints.GETUSERADDRESS);
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatusCode(statusCode);


	}
	/**
	 * @Description Used to maintain the get user address success msg validation step
	 * @param expGetAddressOkMsg
	 */

	@Then("User get response body for address and verify the Get existing address response message matches {string}")
	public void user_get_response_body_for_address_and_verify_the_get_existing_address_response_message_matches(String expGetAddressOkMsg) {
		GetUserAddress_Output_Pojo getUserAddress_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
		String message = getUserAddress_Output_Pojo.getMessage();
		
		HookClass.sc.log("Verify OK"+"expected value: "+expGetAddressOkMsg + " actual value:"+message);
		Assert.assertEquals("Verify OK", expGetAddressOkMsg, message);

	}
	/**
	 * @Description Used to maintain add request body for address id step
	 */

	@When("User add request body for delete address")
	public void user_add_request_body_for_delete_address() {
		DeleteUserAddress_Input_Pojo deleteUserAddress = payload.deleteUserAddress(address_id);
		addBody(deleteUserAddress);


	}
	/**
	 * @Description Used to send the request type and delete user address endpoint step
	 * @param type
	 */
	@When("User sent {string} request for Delete existing address")
	public void user_sent_request_for_delete_existing_address(String type) {

		response = requestType(type, Endpoints.DELETEUSERADDRESS);
		int statusCode = getStatusCode(response);
		TC1_LoginStep.globalDatas.setStatusCode(statusCode);


	}
	/**
	 * @Description Used to maintain the delete user address success msg validation step
	 * @param expDeleteAddressSuccessful
	 */
	@Then("User verify the Delete existing address response message matches {string}")
	public void user_verify_the_delete_existing_address_response_message_matches(String expDeleteAddressSuccessful) {
		DeleteUserAddress_Output_Pojo deleteUserAddress_Output_Pojo = response.as(DeleteUserAddress_Output_Pojo.class);
		String message = deleteUserAddress_Output_Pojo.getMessage();
		
		HookClass.sc.log("Verify Address deleted successfully"+"expected value: "+expDeleteAddressSuccessful + " actual value:"+message);
		Assert.assertEquals("Verify Address deleted successfully", expDeleteAddressSuccessful, message);

	}













}
