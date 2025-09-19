package hotelmanagement.models;

public class Receptionist {
    public int getRec_id() {
		return rec_id;
	}
	public void setRec_id(int rec_id) {
		this.rec_id = rec_id;
	}
	public String getRec_password() {
		return rec_password;
	}
	public void setRec_password(String rec_password) {
		this.rec_password = rec_password;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	private int rec_id;
    private String rec_password;
    private String phone;
    private String email;
}
