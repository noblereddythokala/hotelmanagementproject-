package hotelmanagement.interfaces;

import java.util.HashSet;

import hotelmanagement.models.Guest;

public interface GuestServiceInterface {
    void addGuest(Guest g);
    void removeGuest(int guest_id);
    HashSet<Guest> showDetails();
    void updateInfo(int guest_id, String newEmail, String newContact, String newAddress);
}
