package mypackage.model;

public class UserModel {
	
	private int user_id;
	private String user_name;
	private String email_address;
	private String mobile_number;
	private String city;
	private String role;
	
	public UserModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public UserModel(int user_id, String user_name, String email_address, String mobile_number, String city,
			 String role) {
		super();
		this.user_id = user_id;
		this.user_name = user_name;
		this.email_address = email_address;
		this.mobile_number = mobile_number;
		this.city = city;
		this.role = role;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getEmail_address() {
		return email_address;
	}
	public void setEmail_address(String email_address) {
		this.email_address = email_address;
	}
	public String getMobile_number() {
		return mobile_number;
	}
	public void setMobile_number(String mobile_number) {
		this.mobile_number = mobile_number;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	


}
