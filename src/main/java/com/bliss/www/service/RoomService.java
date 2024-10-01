package com.bliss.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Room;
import com.bliss.www.repository.RoomRepository;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    // Create a new room
    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    // Get room by ID
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Get rooms by hostel name
    public List<Room> getRoomsByHostelName(String hostelName) {
        return roomRepository.findByHostelName(hostelName);
    }

    // Update a room
    public Room updateRoom(Long id, Room roomDetails) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));

        room.setRoomNumber(roomDetails.getRoomNumber());
        room.setCapacity(roomDetails.getCapacity());
        room.setFee(roomDetails.getFee());
        room.setHostelName(roomDetails.getHostelName());

        return roomRepository.save(room);
    }

    // Delete a room
    public void deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));
        roomRepository.delete(room);
    }
    public List<Room> getReviewsByHostelName(String hostelName) {
        return roomRepository.findByHostelName(hostelName);
    }
}