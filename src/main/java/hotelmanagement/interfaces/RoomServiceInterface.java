package hotelmanagement.interfaces;

import java.util.HashSet;

import hotelmanagement.models.Room;

public interface RoomServiceInterface {
    void updateCondition(int room_id, String newCondition);
    void updateRent(int room_id, int newRent);
    HashSet<Room> viewDetails();
}
