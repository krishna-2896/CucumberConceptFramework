package com.pojo;
/**
 * @Description Used to maintain the search product output pojo response body
 * @author Krishna
 * @27/09/2022
 */
import java.util.ArrayList;

public class SearchProduct_Output_Pojo {

	/**
	 * @Description Used to maintain the search product output pojo private variables
	 */

	private int status;
	private String message;
	private ArrayList<SearchData> data;
	private String currency;

	/**
	 * @Description Used to maintain the search product output pojo getters and seeters methods
	 * @return int
	 * @return String
	 * @return ArrayList<SearchData>
	 */

	public int getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
	public ArrayList<SearchData> getData() {
		return data;
	}
	public String getCurrency() {
		return currency;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setData(ArrayList<SearchData> data) {
		this.data = data;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}


}
