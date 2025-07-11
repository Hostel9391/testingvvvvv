package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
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

import com.bliss.www.model.HostelImages;
import com.bliss.www.service.HostelImagesService;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "https://hostelmobileapp.netlify.app/")
@ComponentScan(basePackages = {"com.bliss.www.controller", "com.bliss.www.service"})
public class HostelImagesController {

    @Autowired
    private HostelImagesService service;

    // Upload multiple images as multipart files along with hostelid parameter
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImages(
            @RequestParam("hostelid") Integer hostelid,
            @RequestParam("images") List<MultipartFile> images) {
        try {
            service.saveImages(images, hostelid);  // Service method handles MultipartFile list
            return ResponseEntity.ok("Images uploaded successfully.");
        } catch (Exception e) {
            e.printStackTrace(); // Good to log exceptions
            return ResponseEntity.status(500).body("Failed to upload images: " + e.getMessage());
        }
    }

    // Get all images
    @GetMapping
    public ResponseEntity<List<HostelImages>> getAllImages() {
        return ResponseEntity.ok(service.getAllImages());
    }

    // Get image by ID
    @GetMapping("/{id}")
    public ResponseEntity<HostelImages> getImageById(@PathVariable Long id) {
        return service.getImageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get images by Hostel ID
    @GetMapping("/hostel/{hostelid}")
    public ResponseEntity<List<HostelImages>> getImagesByHostelId(@PathVariable Integer hostelid) {
        return ResponseEntity.ok(service.getImagesByHostelId(hostelid));
    }

    // Update image details by ID (you may want to update image or hostelid)
    @PutMapping("/{id}")
    public ResponseEntity<HostelImages> updateImage(@PathVariable Long id, @RequestBody HostelImages image) {
        return service.updateImage(id, image)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete image by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteImage(@PathVariable Long id) {
        boolean deleted = service.deleteImage(id);
        if (deleted) {
            return ResponseEntity.ok("Image deleted.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
