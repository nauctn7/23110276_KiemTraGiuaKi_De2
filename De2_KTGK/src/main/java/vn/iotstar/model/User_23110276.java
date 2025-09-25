package vn.iotstar.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class User_23110276 implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer id;            // PK
	private String email;
	private String fullname;
	private Integer phone;         // INT (y đúc hình)
	private String passwd;         // VARCHAR(32)
	private Timestamp signupDate;  // DATETIME
	private Timestamp lastLogin;   // DATETIME
	private Boolean isAdmin;     
	public User_23110276() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public Integer getPhone() {
		return phone;
	}
	public void setPhone(Integer phone) {
		this.phone = phone;
	}
	public String getPasswd() {
		return passwd;
	}
	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}
	public Timestamp getSignupDate() {
		return signupDate;
	}
	public void setSignupDate(Timestamp signupDate) {
		this.signupDate = signupDate;
	}
	public Timestamp getLastLogin() {
		return lastLogin;
	}
	public void setLastLogin(Timestamp lastLogin) {
		this.lastLogin = lastLogin;
	}
	public Boolean getIsAdmin() {
		return isAdmin;
	}
	public void setIsAdmin(Boolean isAdmin) {
		this.isAdmin = isAdmin;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", email=" + email + ", fullname=" + fullname + ", phone=" + phone + ", passwd="
				+ passwd + ", signupDate=" + signupDate + ", lastLogin=" + lastLogin + ", isAdmin=" + isAdmin + "]";
	}
	

}
