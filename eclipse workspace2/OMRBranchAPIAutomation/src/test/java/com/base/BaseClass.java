package com.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
/**
 * Description Used to maintain the reusable method
 * @author Krishna
 * 27/09/2022
 *
 */

public class BaseClass {

	RequestSpecification reqSpec;
	public static Response response;
	/**
	 * @Description Used to maintain the add header method
	 * @param key
	 * @param value
	 */

	public void addHeader(String key, String value) {

		reqSpec = RestAssured.given().header(key, value);

	}
	/**
	 * @Description Used to maintain the query parameter method
	 * @param key
	 * @param value
	 */

	public void queryParam(String key, String value) {
		reqSpec = reqSpec.queryParam(key, value);

	}
	/**
	 * @Description Used to maintain the path parameter method
	 * @param key
	 * @param value
	 */

	public void pathParam(String key, String value) {
		reqSpec = reqSpec.pathParam(key, value);

	}
	/**
	 * @Description Used to maintain the add body using string argument method
	 * @param body
	 */

	public void addBody(String body) {
		reqSpec = reqSpec.body(body);

	}
	/**
	 * @Description Used to maintain the add body using object argument method
	 * @param body
	 */
	public void addBody(Object body) {
		reqSpec = reqSpec.body(body);

	}
	/**
	 * @Description Used to maintain the request type method
	 * @param type
	 * @param endpoint
	 * @return
	 */

	public Response requestType(String type, String endpoint) {

		switch (type) {
		case "GET":
			response = reqSpec.log().all().get(endpoint);
			break;

		case "POST":
			response = reqSpec.log().all().post(endpoint);
			break;

		case "PUT":
			response = reqSpec.log().all().put(endpoint);
			break;

		case "DELETE":
			response = reqSpec.log().all().delete(endpoint);
			break;

		default:
			break;
		}
		return response;

	}
	/**
	 * @Description Used to maintain the get status code method
	 * @param response
	 * @return int
	 */

	public int getStatusCode(Response response) {
		int statusCode = response.getStatusCode();
		return statusCode;

	}
	/**
	 * @Description Used to maintain the get as string method
	 * @param response
	 * @return String
	 */

	public String getResBodyAsString(Response response) {
		String asString = response.asString();
		return asString;

	}
	/**
	 * @Description Used to maintain the get as pretty string method
	 * @param response
	 * @return
	 */

	public String getResBodyAsPrettyString(Response response) {
		String asPrettyString = response.asPrettyString();
		return asPrettyString;

	}
	/**
	 * @Description Used to maintain the basic authentication method
	 * @param userName
	 * @param passWord
	 */
	public void basicAuth(String userName,String passWord) {
		reqSpec.auth().preemptive().basic(userName,passWord);

	}
	/**
	 * @Description Used to maintain the add headers method
	 * @param headers
	 */
	public void addHeaders(Headers headers) {
		reqSpec=RestAssured.given().headers(headers);

	}

	/**
	 * @Description Used to get the value from property file
	 * @param key
	 * @return String
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	public static String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
		Properties properties=new Properties();
		properties.load(new FileInputStream(System.getProperty("user.dir")+"\\Config\\Config.properties"));
		return(String)properties.get(key);
	}
	/**
	 * @Description Used to upload file from local disk method
	 * @param key
	 * @param value
	 */
	public void formData(String key,File value) {
		reqSpec.multiPart(key,value);

	}


}
