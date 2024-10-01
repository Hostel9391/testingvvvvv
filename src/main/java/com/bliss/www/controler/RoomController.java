package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.Room;
import com.bliss.www.service.RoomService;

@CrossOrigin(origins = "https://hostelmobileapp.netlify.app/")
@ComponentScan(basePackages = {"com.bliss.www.controller", "com.bliss.www.service"})
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // Create a new room
    @PostMapping("/addroom")
    public Room createRoom(@RequestBody Room room) {
        return roomService.createRoom(room);
    }

    // Get a room by ID
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }

    // Get all rooms
    @GetMapping("/getroom")
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    // Get rooms by hostel name
    @GetMapping("/byHostelName")
    public List<Room> getRoomsByHostelName(@RequestParam String hostelName) {
        return roomService.getRoomsByHostelName(hostelName);
    }

    // Update a room
    @PutMapping("/updateroom/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room roomDetails) {
        return roomService.updateRoom(id, roomDetails);
    }

    // Delete a room
    @DeleteMapping("/deleteroom/{id}")
    public void deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
    }
    @GetMapping("/rooms/{hostelName}")
    public ResponseEntity<List<Room>> getReviewsByHostelName(@PathVariable String hostelName) {
        List<Room> room = roomService.getReviewsByHostelName(hostelName);
        return new ResponseEntity<>(room, HttpStatus.OK);
    }
}