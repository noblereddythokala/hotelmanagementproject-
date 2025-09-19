package hotelmanagement.models;

public class Room {
	private boolean isAvailable = true;
    public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public int getRoom_id() {
		return room_id;
	}
	public void setRoom_id(int room_id) {
		this.room_id = room_id;
	}
	public float getRoom_size() {
		return room_size;
	}
	public void setRoom_size(float room_size) {
		this.room_size = room_size;
	}
	public int getNo_of_beds() {
		return no_of_beds;
	}
	public void setNo_of_beds(int no_of_beds) {
		this.no_of_beds = no_of_beds;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public int getRent() {
		return rent;
	}
	public void setRent(int rent) {
		this.rent = rent;
	}
	private int room_id;
    private float room_size;
    private int no_of_beds;
    private String condition;
    private int rent;
}
