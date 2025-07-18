package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.RoomDetails;
import com.bliss.www.repository.RoomDetailsRepository;

@Service
public class RoomDetailsService {

    @Autowired
    private RoomDetailsRepository repository;

    public List<RoomDetails> getAllRooms() {
        return repository.findAll();
    }

    public Optional<RoomDetails> getRoomById(Integer id) {
        return repository.findById(id);
    }

    public RoomDetails createRoom(RoomDetails roomDetails) {
        return repository.save(roomDetails);
    }
    
    public List<RoomDetails> getRoomsByHostelId(Integer hostelId) {
        return repository.findByHostelId(hostelId);
    }
    
    public List<String> getRoomNosByHostelId(Integer hostelId) {
        return repository.findRoomNosByHostelId(hostelId);
    }


    public RoomDetails updateRoom(Integer id, RoomDetails updatedRoom) {
        Optional<RoomDetails> optionalRoom = repository.findById(id);
        if (optionalRoom.isPresent()) {
            RoomDetails existingRoom = optionalRoom.get();
            existingRoom.setHostelId(updatedRoom.getHostelId());
            existingRoom.setRoomNo(updatedRoom.getRoomNo());
            existingRoom.setCapacity(updatedRoom.getCapacity());
            existingRoom.setFees(updatedRoom.getFees());
            existingRoom.setIsDeleted(updatedRoom.getIsDeleted());
            return repository.save(existingRoom);
        } else {
            return null;  // or throw exception
        }
    }

    public boolean deleteRoom(Integer id) {
        Optional<RoomDetails> optionalRoom = repository.findById(id);
        if (optionalRoom.isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}