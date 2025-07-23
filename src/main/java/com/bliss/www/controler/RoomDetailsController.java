package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.bliss.www.model.RoomDetails;
import com.bliss.www.service.RoomDetailsService;

@RestController
@RequestMapping("/api/roomsDetails")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
public class RoomDetailsController {

    @Autowired
    private RoomDetailsService service;

    @GetMapping
    public List<RoomDetails> getAllRooms() {
        return service.getAllRooms();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomDetails> getRoomById(@PathVariable Integer id) {
        return service.getRoomById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RoomDetails createRoom(@RequestBody RoomDetails roomDetails) {
        return service.createRoom(roomDetails);
    }
    
    @GetMapping("/hostel/{hostelId}")
    public List<RoomDetails> getRoomsByHostelId(@PathVariable Integer hostelId) {
        return service.getRoomsByHostelId(hostelId);
    }
    
    @GetMapping("/roomNos")
    public List<String> getRoomNosByHostelId(@RequestParam Integer hostelId) {
        return service.getRoomNosByHostelId(hostelId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomDetails> updateRoom(@PathVariable Integer id, @RequestBody RoomDetails roomDetails) {
        RoomDetails updatedRoom = service.updateRoom(id, roomDetails);
        if (updatedRoom == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedRoom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Integer id) {
        boolean deleted = service.deleteRoom(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
