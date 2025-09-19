package hotelmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import hotelmanagement.interfaces.ReceptionistServiceInterface;
import hotelmanagement.models.Receptionist;

@RestController
@RequestMapping("/receptionist")
public class ReceptionistController {

    @Autowired
    ReceptionistServiceInterface receptionistService;

    @PostMapping("/addRecord")
    public void addRecord(@RequestBody Receptionist r) {
        receptionistService.addRecord(r);
    }

    @PostMapping("/bookRoom")
    public void bookRoom(@RequestParam int rec_id,
                         @RequestParam int guest_id,
                         @RequestParam int room_id) {
        receptionistService.bookRoom(rec_id, guest_id, room_id);
    }


    @PostMapping("/generateBill/{id}")
    public void generateBill(@PathVariable int id) {
        receptionistService.generateBill(id);
    }
}
