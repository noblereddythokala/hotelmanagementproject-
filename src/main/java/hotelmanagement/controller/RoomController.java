package hotelmanagement.controller;

import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import hotelmanagement.interfaces.RoomServiceInterface;
import hotelmanagement.models.Room;

@RestController
@RequestMapping("/room")
public class RoomController {

    @Autowired
    RoomServiceInterface roomService;

    @PutMapping("/updateCondition/{id}")
    public void updateCondition(@PathVariable int id, @RequestParam String condition) {
        roomService.updateCondition(id, condition);
    }

    @PutMapping("/updateRent/{id}")
    public void updateRent(@PathVariable int id, @RequestParam int rent) {
        roomService.updateRent(id, rent);
    }

    @GetMapping("/viewDetails")
    public HashSet<Room> viewDetails() {
        return roomService.viewDetails();
    }
}
