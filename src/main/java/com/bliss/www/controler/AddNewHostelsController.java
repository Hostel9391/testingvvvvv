package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.AddNewHostelsDTO;
import com.bliss.www.model.AddNewHostels;
import com.bliss.www.service.AddNewHostelsService;

@RestController
@RequestMapping("/api/addnewhostels")
@CrossOrigin(origins = "http://localhost:3000")
public class AddNewHostelsController {

    @Autowired
    private AddNewHostelsService hostelService;

    // Create hostel with image upload
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AddNewHostels> createHostel(
            @ModelAttribute AddNewHostels hostel,
            @RequestPart("image") MultipartFile image) throws IOException {
        
        hostel.setHostelProfileImage(image.getBytes());
        AddNewHostels saved = hostelService.saveHostel(hostel);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all hostels
    @GetMapping
    public ResponseEntity<List<AddNewHostels>> getAll() {
        return ResponseEntity.ok(hostelService.getAllHostels());
    }

    // Get hostel by ID
    @GetMapping("/{id}")
    public ResponseEntity<AddNewHostels> getById(@PathVariable Long id) {
        return hostelService.getHostelById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get by OwnerId with DTO including Base64 image string
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<AddNewHostelsDTO>> getByOwnerId(@PathVariable int ownerId) {
        try {
            List<AddNewHostels> hostels = hostelService.getByOwnerId(ownerId);
            List<AddNewHostelsDTO> dtoList = hostels.stream()
                .map(AddNewHostelsDTO::new)
                .collect(Collectors.toList());
            return ResponseEntity.ok(dtoList);
        } catch (Exception e) {
            e.printStackTrace();  // Logs full stack trace of 500 error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Update hostel (with optional image update)
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AddNewHostels> updateHostel(
            @PathVariable Long id,
            @ModelAttribute AddNewHostels hostel,
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {

        if (image != null) {
            hostel.setHostelProfileImage(image.getBytes());
        }

        return hostelService.updateHostel(id, hostel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete hostel
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHostel(@PathVariable Long id) {
        hostelService.deleteHostel(id);
        return ResponseEntity.noContent().build();
    }
}
