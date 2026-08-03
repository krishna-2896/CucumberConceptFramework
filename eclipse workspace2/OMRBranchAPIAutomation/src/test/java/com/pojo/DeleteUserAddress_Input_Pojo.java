package com.pojo;
/**
 * @Description Used to maintain the delete user address input pojo response
 *              body
 * @author Krishna
 * @27/09/2022
 */

public class DeleteUserAddress_Input_Pojo {
	/**
	 * @Description Used to maintain the delete user address input pojo private
	 *              variable
	 */
	private String address_id;
	/**
	 * @Description Used to maintain the delete user address input pojo
	 *              parameterized constructor to pass all inputs
	 * @param address_id
	 */

	public DeleteUserAddress_Input_Pojo(String address_id) {
		super();
		this.address_id = address_id;
	}
	/**
	 * @Description Used to maintain the delete user address input pojo getters and
	 *              setters methods
	 * @return String
	 */
	public String getAddress_id() {
		return address_id;
	}


	public void setAddress_id(String address_id) {
		this.address_id = address_id;
	}

}
