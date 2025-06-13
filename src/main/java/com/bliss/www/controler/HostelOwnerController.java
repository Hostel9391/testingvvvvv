package com.bliss.www.controler;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.service.HostelOwnerService;

@RestController
@RequestMapping("/api/hostel-owners")
public class HostelOwnerController {

    @Autowired
    private HostelOwnerService service;

    @PostMapping
    public HostelOwner createOwner(@RequestBody HostelOwner owner) {
        return service.createOwner(owner);
    }

    @GetMapping("/getAll")
    public List<HostelOwner> getAllOwners() {
        return service.getAllOwners();
    }

    @GetMapping("/{id}")
    public Optional<HostelOwner> getOwnerById(@PathVariable Integer id) {
        return service.getOwnerById(id);
    }

    @PutMapping("/{id}")
    public HostelOwner updateOwner(@PathVariable Integer id, @RequestBody HostelOwner owner) {
        return service.updateOwner(id, owner);
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable Integer id) {
        service.deleteOwner(id);
    }

    @PostMapping("/{id}/upload-images")
    public HostelOwner uploadImages(
            @PathVariable Integer id,
            @RequestParam(required = false) MultipartFile profileImage,
            @RequestParam(required = false) MultipartFile aadharFrontImage,
            @RequestParam(required = false) MultipartFile aadharBackImage
    ) throws Exception {
        return service.uploadImages(id, profileImage, aadharFrontImage, aadharBackImage);
    }

    @GetMapping("/{id}/profile-image")
    public ResponseEntity<byte[]> getProfileImage(@PathVariable Integer id) {
        byte[] image = service.getProfileImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }

    @GetMapping("/{id}/aadhar-front-image")
    public ResponseEntity<byte[]> getAadharFrontImage(@PathVariable Integer id) {
        byte[] image = service.getAadharFrontImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }

    @GetMapping("/{id}/aadhar-back-image")
    public ResponseEntity<byte[]> getAadharBackImage(@PathVariable Integer id) {
        byte[] image = service.getAadharBackImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                .body(image);
    }
}
