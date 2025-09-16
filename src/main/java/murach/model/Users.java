package murach.model;

import java.io.Serializable;

public class Users implements Serializable {
	// implements Serializable để Object khi khởi tạo được lưu trong HttpSession an toàn.
	private String firstName;
	private String lastName;
	private String email;
	private String gender;
	private String dateOfBirth; 
	private String heardFrom;
	private boolean wantsUpdates; 
	private boolean emailOK; 
	private String comments;
	private String contactVia;

	// Constructor mặc định (no-args) để Servlet có thể dễ dàng khởi tạo Object
	public Users() {
		this.firstName = "";
		this.lastName = "";
		this.email = "";
		this.gender = "";
		this.dateOfBirth = "";
		this.heardFrom = "";
		this.wantsUpdates = false;
		this.emailOK = false;
		this.comments = "";
		this.contactVia = "";
	}
	
	// Constructor đầy đủ (all-args): tiện khi bạn muốn tạo object nhanh với đầy đủ dữ liệu.
	public Users(String firstName, String lastName, String email, String gender, String dateOfBirth,
			String heardFrom, boolean wantsUpdates, boolean emailOK, String comments, String contactVia) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.heardFrom = heardFrom;
		this.wantsUpdates = wantsUpdates;
		this.emailOK = emailOK;
		this.comments = comments;
		this.contactVia = contactVia;
	}

	// Getters/Setters -> map với EL
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getHeardFrom() {
		return heardFrom;
	}

	public void setHeardFrom(String heardFrom) {
		this.heardFrom = heardFrom;
	}

	public boolean isWantsUpdates() {
		return wantsUpdates;
	}

	public void setWantsUpdates(boolean wantsUpdates) {
		this.wantsUpdates = wantsUpdates;
	}

	public boolean isEmailOK() {
		return emailOK;
	}

	public void setEmailOK(boolean emailOK) {
		this.emailOK = emailOK;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getContactVia() {
		return contactVia;
	}

	public void setContactVia(String contactVia) {
		this.contactVia = contactVia;
	}

	// Helper để hiển thị Yes/No trong JSP (tuỳ chọn)
	// Helper methods: cung cấp dữ liệu đã “chế biến” để hiển thị dễ hiểu hơn.
	// Giúp hiển thị logic thân thiện hơn bên JSP (tránh phải xử lý boolean trực tiếp).
	public String getWantsUpdatesText() {
		return wantsUpdates ? "YES" : "NO";
	}

	public String getEmailOKText() {
		return emailOK ? "YES" : "NO";
	}
}
