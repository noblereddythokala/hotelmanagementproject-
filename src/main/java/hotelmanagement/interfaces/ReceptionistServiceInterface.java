package hotelmanagement.interfaces;

import hotelmanagement.models.Receptionist;

public interface ReceptionistServiceInterface {
    void addRecord(Receptionist r);
    void bookRoom(int rec_id, int guest_id, int room_id);
    void generateBill(int rec_id);
}
