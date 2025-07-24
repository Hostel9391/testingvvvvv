package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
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
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.PasswordChangeRequest;
import com.bliss.www.model.HostelOwner;
import com.bliss.www.service.HostelOwnerService;

@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
@RestController
@RequestMapping("/api/hostel-owners")
public class HostelOwnerController {

    @Autowired
    private HostelOwnerService service;

    @PostMapping("/upload-owner")
    public HostelOwner uploadOwnerWithImages(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam Long phoneNumber,
            @RequestParam String email,
            @RequestParam String permanentAddress,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role,
            @RequestParam(required = false) MultipartFile profileImage,
            @RequestParam(required = false) MultipartFile aadharFrontImage,
            @RequestParam(required = false) MultipartFile aadharBackImage
    ) throws IOException {
        return service.saveOwnerWithImages(
                firstName, lastName, phoneNumber, email, permanentAddress,
                username, password, role,
                profileImage, aadharFrontImage, aadharBackImage
        );
    }

    @GetMapping("/getAll")
    public List<HostelOwner> getAllOwners() {
        return service.getAllOwners();
    }

    @GetMapping("/{id}")
    public Optional<HostelOwner> getOwnerById(@PathVariable Long id) {
        return service.getOwnerById(id);
    }

    @PutMapping("/{id}")
    public HostelOwner updateOwner(@PathVariable Long id, @RequestBody HostelOwner owner) {
        return service.updateOwner(id, owner);
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable Long id) {
        service.deleteOwner(id);
    }

    @GetMapping("/{id}/profile-image")
    public ResponseEntity<byte[]> getProfileImage(@PathVariable Long id) {
        byte[] image = service.getProfileImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }

    @GetMapping("/{id}/aadhar-front-image")
    public ResponseEntity<byte[]> getAadharFrontImage(@PathVariable Long id) {
        byte[] image = service.getAadharFrontImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }

    @GetMapping("/{id}/aadhar-back-image")
    public ResponseEntity<byte[]> getAadharBackImage(@PathVariable Long id) {
        byte[] image = service.getAadharBackImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password) {
        try {
            Optional<HostelOwner> owner = service.login(username, password);
            if (owner.isPresent()) {
                return ResponseEntity.ok(owner.get());
            } else {
                return ResponseEntity.status(401).body("Invalid username, password, or role not authorized");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
    
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String username, @RequestParam String email) {
        return service.resetPassword(username, email);
    }
    
    @PostMapping("/{id}/change-password")
    public ResponseEntity<?> changePassword(@PathVariable Long id,
                                            @RequestBody PasswordChangeRequest request) {
        try {
        	service.changePassword(id, request);
            return ResponseEntity.ok("Password changed successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

