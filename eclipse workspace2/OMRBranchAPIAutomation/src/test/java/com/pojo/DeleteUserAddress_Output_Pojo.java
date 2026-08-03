package com.pojo;
/**
 * @Description Used to maintain the delete user address output pojo response body
 * @author Krishna
 * @27/09/2022
 */
public class DeleteUserAddress_Output_Pojo {
	/**
	 * @Description Used to maintain the delete user address output pojo private variables
	 */
	private int status;
	private String message;
	/**
	 * @Description Used to maintain the delete user address output pojo getters and setters methods
	 * @return int
	 * @return String
	 */
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}


}
