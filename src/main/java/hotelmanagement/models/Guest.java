package hotelmanagement.models;

public class Guest {

    public Room getRoom() {
		return room;
	}
	 public void setRoom(Room room) {
		 this.room = room;
	 }
	private int guest_id;
    public int getGuest_id() {
		return guest_id;
	}
	public void setGuest_id(int guest_id) {
		this.guest_id = guest_id;
	}
	public String getGuest_name() {
		return guest_name;
	}
	public void setGuest_name(String guest_name) {
		this.guest_name = guest_name;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	private String guest_name;
    private String contact;
    private String email;
    private String address;
    private Room room;
}
