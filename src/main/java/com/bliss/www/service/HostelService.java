package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Hostel;
import com.bliss.www.repository.HostelRepository;

@Service
public class HostelService {

	 @Autowired
	    private HostelRepository hostelRepository;

	    public List<Hostel> getAllHostels() {
	        return hostelRepository.findAll();
	    }

	    public Hostel getHostelById(Long id) {
	        return hostelRepository.findById(id).orElse(null);
	    }

	    public Hostel createHostel(Hostel hostel) {
	        return hostelRepository.save(hostel);
	    }

	    public void deleteHostel(Long id) {
	        hostelRepository.deleteById(id);
	    }
	    public List<Hostel> getHostelsByUserId(Long userId) {
	        return hostelRepository.findByUserId(userId);
	    }
	    public List<Hostel> getReviewsByHostelName(String hostelName) {
	        return hostelRepository.findByHostelName(hostelName);
	    }

	    public Hostel updateHostel(Long id, Hostel hostelDetails) {
	        Optional<Hostel> optionalHostel = hostelRepository.findById(id);
	        if (optionalHostel.isPresent()) {
	            Hostel existingHostel = optionalHostel.get();
	            existingHostel.setUserId(hostelDetails.getUserId());
	            existingHostel.setHostelName(hostelDetails.getHostelName());
	            existingHostel.setLocation(hostelDetails.getLocation());
	            return hostelRepository.save(existingHostel);
	        } else {
	            throw new RuntimeException("Hostel not found with id: " + id); // Handle not found scenario
	        }
	    }
}