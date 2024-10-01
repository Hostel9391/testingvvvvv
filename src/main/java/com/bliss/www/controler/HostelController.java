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
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.Hostel;
import com.bliss.www.service.HostelService;

@CrossOrigin(origins = "https://hostelmobileapp.netlify.app/")
@ComponentScan(basePackages = {"com.bliss.www.controller", "com.bliss.www.service"})
@RestController
@RequestMapping("/api/hostels")
public class HostelController {

	 @Autowired
	    private HostelService hostelService;

	    @GetMapping("/gethostels")
	    public List<Hostel> getAllHostels() {
	        return hostelService.getAllHostels();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Hostel> getHostelById(@PathVariable Long id) {
	        Hostel hostel = hostelService.getHostelById(id);
	        return hostel != null ? ResponseEntity.ok(hostel) : ResponseEntity.notFound().build();
	    }

	    @PostMapping("/addhostels")
	    public ResponseEntity<Hostel> createHostel(@RequestBody Hostel hostel) {
	        Hostel createdHostel = hostelService.createHostel(hostel);
	        return ResponseEntity.status(HttpStatus.CREATED).body(createdHostel);
	    }

	    @DeleteMapping("/delete/{id}")
	    public ResponseEntity<Void> deleteHostel(@PathVariable Long id) {
	        hostelService.deleteHostel(id);
	        return ResponseEntity.noContent().build();
	    }
	    @GetMapping("/user/{userId}")
	    public List<Hostel> getHostelsByUserId(@PathVariable Long userId) {
	        return hostelService.getHostelsByUserId(userId);
	    }
	    @GetMapping("/hostel/{hostelName}")
	    public ResponseEntity<List<Hostel>> getReviewsByHostelName(@PathVariable String hostelName) {
	        List<Hostel> hostel = hostelService.getReviewsByHostelName(hostelName);
	        return new ResponseEntity<>(hostel, HttpStatus.OK);
	    }
	    
	    @PutMapping("/update/{id}")
	    public ResponseEntity<Hostel> updateHostel(@PathVariable Long id, @RequestBody Hostel hostelDetails) {
	        Hostel updatedHostel = hostelService.updateHostel(id, hostelDetails);
	        return ResponseEntity.ok(updatedHostel);
	    }
	    
}