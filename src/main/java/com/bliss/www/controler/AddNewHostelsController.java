package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
import java.util.Map;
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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.AddNewHostelsDTO;
import com.bliss.www.model.AddNewHostels;
import com.bliss.www.model.HostelOwner;
import com.bliss.www.service.AddNewHostelsService;

@RestController
@RequestMapping("/api/addnewhostels")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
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
    @PutMapping("/owner/{ownerId}/description")
    public ResponseEntity<AddNewHostels> updateHostelDescriptionByOwnerId(
            @PathVariable int ownerId,
            @RequestBody Map<String, String> request) {

        String newDescription = request.get("hostelDescription");

        return hostelService.updateHostelDescriptionByOwnerId(ownerId, newDescription)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AddNewHostels> updateHostelImageById(
            @PathVariable Long id,
            @RequestParam("image") MultipartFile image) {
        try {
            byte[] imageBytes = image.getBytes();
            return hostelService.updateHostelImageById(id, imageBytes)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}/google-map-address")
    public ResponseEntity<String> updateGoogleMapAddressById(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String newAddress = request.get("googleMapAddress");

        if (newAddress == null || newAddress.isEmpty()) {
            return ResponseEntity.badRequest().body("googleMapAddress is required");
        }

        boolean updated = hostelService.updateGoogleMapAddressById(id, newAddress);

        if (updated) {
            return ResponseEntity.ok("Address updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}/description")
    public ResponseEntity<AddNewHostels> updateHostelDescriptionById(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String newDescription = request.get("hostelDescription");

        return hostelService.updateHostelDescriptionById(id, newDescription)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete hostel
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHostel(@PathVariable Long id) {
        hostelService.deleteHostel(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/api/addnewhostels/{hostelId}/owner")
    public ResponseEntity<HostelOwner> getHostelOwner(@PathVariable Long hostelId) {
        HostelOwner owner = hostelService.getHostelOwnerByHostelId(hostelId);
        return owner != null ? ResponseEntity.ok(owner) : ResponseEntity.notFound().build();
    }

}
