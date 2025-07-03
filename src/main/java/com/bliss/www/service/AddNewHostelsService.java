package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bliss.www.model.AddNewHostels;
import com.bliss.www.repository.AddNewHostelsRepository;

@Service
public class AddNewHostelsService {

    @Autowired
    private AddNewHostelsRepository hostelRepo;

    @Transactional  // transactional so save happens within a transaction
    public AddNewHostels saveHostel(AddNewHostels hostel) {
        return hostelRepo.save(hostel);
    }

    @Transactional(readOnly = true) // read-only transaction for fetching all
    public List<AddNewHostels> getAllHostels() {
        return hostelRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<AddNewHostels> getHostelById(Long id) {
        return hostelRepo.findById(id);
    }

    @Transactional(readOnly = true)
    public List<AddNewHostels> getByOwnerId(int ownerId) {
        return hostelRepo.findByOwnerId(ownerId);
    }

    @Transactional
    public Optional<AddNewHostels> updateHostel(Long id, AddNewHostels updatedHostel) {
        return hostelRepo.findById(id).map(existing -> {
            existing.setHostelName(updatedHostel.getHostelName());
            existing.setHostelDescription(updatedHostel.getHostelDescription());
            existing.setHostelAddress(updatedHostel.getHostelAddress());
            existing.setHostelType(updatedHostel.getHostelType());
            existing.setCity(updatedHostel.getCity());
            existing.setLocation(updatedHostel.getLocation());
            existing.setOwnerId(updatedHostel.getOwnerId());
            if (updatedHostel.getHostelProfileImage() != null && updatedHostel.getHostelProfileImage().length > 0) {
                existing.setHostelProfileImage(updatedHostel.getHostelProfileImage());
            }
            return hostelRepo.save(existing);
        });
    }

    @Transactional
    public void deleteHostel(Long id) {
        hostelRepo.deleteById(id);
    }
}
