package com.pojo;
/**
 * @Description Used to maintain the search product input pojo response body
 * @author Krishna
 * @27/09/2022
 */
public class SearchProduct_Input_Pojo {

	/**
	 * @Description Used to maintain the search product input pojo private variables
	 */

	private String text;

	/**
	 * @Description Used to maintain the search product input pojo getters and setters method
	 * @return String
	 */

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	/**
	 * @Description Used to maintain the search product input pojo parameterized contructor to pass all inputs
	 * @param text
	 */

	public SearchProduct_Input_Pojo(String text) {
		super();
		this.text = text;
	}




}
