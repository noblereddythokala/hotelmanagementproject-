package hotelmanagement.serviceimplementers;

import java.util.HashSet;

import org.springframework.stereotype.Service;

import hotelmanagement.interfaces.GuestServiceInterface;
import hotelmanagement.models.Guest;

@Service
public class GuestServiceImplementor implements GuestServiceInterface {

    HashSet<Guest> guestList = new HashSet<>();

    @Override
    public void addGuest(Guest g) {
        guestList.add(g);
    }

    @Override
    public void removeGuest(int guest_id) {
        guestList.removeIf(guest -> guest.getGuest_id() == guest_id);
    }

    @Override
    public HashSet<Guest> showDetails() {
        return guestList;
    }

    @Override
    public void updateInfo(int guest_id, String newEmail, String newContact, String newAddress) {
        Guest g = guestList.stream()
                .filter(guest -> guest.getGuest_id() == guest_id)
                .findAny()
                .orElse(null);
        if (g != null) {
            g.setEmail(newEmail);
            g.setContact(newContact);
            g.setAddress(newAddress);
        }
    }
}
