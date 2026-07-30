package com.pojo;
/**
 * @Description Used to maintain the login output pojo response body
 * @author Krishna
 * @27/09/2022
 */
public class Login_Output_Pojo {
	/**
	 * @Description Used to maintain the login output pojo private variables
	 */
	private int status;
	private String message;
	private Data data;
	private String refer_msg;
	private int cart_count;
	private String role;
	/**
	 * @Description Used to maintain the login output pojo getters and setters methods
	 * @return int
	 * @return String
	 * @return Data
	 */
	public int getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
	public Data getData() {
		return data;
	}
	public String getRefer_msg() {
		return refer_msg;
	}
	public int getCart_count() {
		return cart_count;
	}
	public String getRole() {
		return role;
	}



}
