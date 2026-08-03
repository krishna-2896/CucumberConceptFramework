package com.global;
/**
 * @Description Used to maintain the global datas
 * @author Krishna
 * @27/09/2022
 */

public class GlobalDatas {
	/**
	 * @Description Used to maintain the global data private variables
	 */
	private int statusCode;
	private String logtoken;
	/**
	 * @Description Used to maintain the global data getters and setters methods
	 * @return int
	 * @return String
	 */

	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public String getLogtoken() {
		return logtoken;
	}
	public void setLogtoken(String logtoken) {
		this.logtoken = logtoken;
	}



}
