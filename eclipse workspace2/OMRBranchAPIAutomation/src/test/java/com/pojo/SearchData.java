package com.pojo;
/**
 * @Description Used to maintain the search product output inner json object pojo response body
 * @author Krishna
 * @26/09/2022
 */
public class SearchData {
	/**
	 * @Description Used to maintain the search product output inner json object pojo private variables
	 */

	private String image;
	private String type;
	private String text;
	private int id;
	private int category_id;

	/**
	 * @Description Used to maintain the search product output inner json object pojo getters and setters methods
	 * @return int
	 * @return String
	 */

	public String getImage() {
		return image;
	}
	public String getType() {
		return type;
	}
	public String getText() {
		return text;
	}
	public int getId() {
		return id;
	}
	public int getCategory_id() {
		return category_id;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setText(String text) {
		this.text = text;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setCategory_id(int category_id) {
		this.category_id = category_id;
	}




}
