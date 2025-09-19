package hotelmanagement.controller;

import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import hotelmanagement.interfaces.GuestServiceInterface;
import hotelmanagement.models.Guest;

@RestController
@RequestMapping("/guest")
public class GuestController {

    @Autowired
    GuestServiceInterface guestService;

    @PostMapping("/add")
    public void addGuest(@RequestBody Guest g) {
        guestService.addGuest(g);
    }

    @DeleteMapping("/remove/{id}")
    public void removeGuest(@PathVariable int id) {
        guestService.removeGuest(id);
    }

    @GetMapping("/showDetails")
    public HashSet<Guest> showDetails() {
        return guestService.showDetails();
    }

    @PutMapping("/updateInfo/{id}")
    public void updateInfo(@PathVariable int id,
                           @RequestParam String email,
                           @RequestParam String contact,
                           @RequestParam String address) {
        guestService.updateInfo(id, email, contact, address);
    }
}
//updated