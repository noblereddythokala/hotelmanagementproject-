package hotelmanagement.serviceimplementers;

import java.util.HashSet;

import org.springframework.stereotype.Service;

import hotelmanagement.interfaces.RoomServiceInterface;
import hotelmanagement.models.Room;

@Service
public class RoomServiceImplementor implements RoomServiceInterface {

    HashSet<Room> roomList = new HashSet<>();

    public RoomServiceImplementor() {
        Room r1 = new Room();
        r1.setRoom_id(101);
        r1.setRoom_size(250.5f);
        r1.setNo_of_beds(2);
        r1.setCondition("Available");
        r1.setRent(1200);
        roomList.add(r1);

        Room r2 = new Room();
        r2.setRoom_id(102);
        r2.setRoom_size(300f);
        r2.setNo_of_beds(3);
        r2.setCondition("Available");
        r2.setRent(1500);
        roomList.add(r2);
    }

    @Override
    public void updateCondition(int room_id, String newCondition) {
        Room r = roomList.stream()
                .filter(room -> room.getRoom_id() == room_id)
                .findAny()
                .orElse(null);
        if (r != null) {
			r.setCondition(newCondition);
		}
    }

    @Override
    public void updateRent(int room_id, int newRent) {
        Room r = roomList.stream()
                .filter(room -> room.getRoom_id() == room_id)
                .findAny()
                .orElse(null);
        if (r != null) {
			r.setRent(newRent);
		}
    }

    @Override
    public HashSet<Room> viewDetails() {
        return roomList;
    }
}
