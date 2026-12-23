package mypackage.model;

public class ChangePasswordModel {
	
	private int user_id;
	private String user_name;
	private String old_password;
	private String new_password;
	private String confirm_password;
	
	public ChangePasswordModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ChangePasswordModel(int user_id, String user_name, String old_password, String new_password,
			String confirm_password) {
		super();
		this.user_id = user_id;
		this.user_name = user_name;
		this.old_password = old_password;
		this.new_password = new_password;
		this.confirm_password = confirm_password;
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
	public String getOld_password() {
		return old_password;
	}
	public void setOld_password(String old_password) {
		this.old_password = old_password;
	}
	public String getNew_password() {
		return new_password;
	}
	public void setNew_password(String new_password) {
		this.new_password = new_password;
	}
	public String getConfirm_password() {
		return confirm_password;
	}
	public void setConfirm_password(String confirm_password) {
		this.confirm_password = confirm_password;
	}
	

}
