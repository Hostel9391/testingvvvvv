package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelUserImages;
import com.bliss.www.service.HostelUserImagesService;

@RestController
@RequestMapping("/hostelUserImages")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
public class HostelUserImagesController {

    @Autowired
    private HostelUserImagesService hostelUserImagesService;

    @PostMapping("/upload_hostelUser_Images")
    public ResponseEntity<String> uploadHostelUserImages(
            @RequestParam("file1") MultipartFile file1,
            @RequestParam("file2") MultipartFile file2,
            @RequestParam("file3") MultipartFile file3) {
        try {
            HostelUserImages saved = hostelUserImagesService.saveOrUpdateHostelUserImages(null, file1, file2, file3);
            return ResponseEntity.ok("HostelUserImages uploaded successfully. ID: " + saved.getId());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Upload failed: " + e.getMessage());
        }
    }

    @PutMapping("/update/{id}/hostelUser_Images")
    public ResponseEntity<String> updateHostelUserImages(
            @PathVariable Long id,
            @RequestParam(value = "file1", required = false) MultipartFile file1,
            @RequestParam(value = "file2", required = false) MultipartFile file2,
            @RequestParam(value = "file3", required = false) MultipartFile file3) {
        try {
            HostelUserImages updated = hostelUserImagesService.saveOrUpdateHostelUserImages(id, file1, file2, file3);
            return ResponseEntity.ok("HostelUserImages updated successfully. ID: " + updated.getId());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Update failed: " + e.getMessage());
        }
    }

    @GetMapping("/getAll_hostelUser_Images")
    public ResponseEntity<List<HostelUserImages>> getAllHostelUserImages() {
        List<HostelUserImages> list = hostelUserImagesService.getAllHostelUserImages();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}/hostelUser_Images")
    public ResponseEntity<HostelUserImages> getHostelUserImagesById(@PathVariable Long id) {
        Optional<HostelUserImages> images = hostelUserImagesService.getHostelUserImagesById(id);
        return images.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/{id}/download/{fileType}")
    public ResponseEntity<Resource> downloadImage(
            @PathVariable Long id,
            @PathVariable String fileType) {
        Optional<HostelUserImages> imagesOpt = hostelUserImagesService.getHostelUserImagesById(id);
        if (imagesOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        HostelUserImages images = imagesOpt.get();

        byte[] data;
        String name;
        String contentType;

        switch (fileType.toLowerCase()) {
            case "file1":
                data = images.getData1();
                name = images.getName1();
                contentType = images.getContentType1();
                break;
            case "file2":
                data = images.getData2();
                name = images.getName2();
                contentType = images.getContentType2();
                break;
            case "file3":
                data = images.getData3();
                name = images.getName3();
                contentType = images.getContentType3();
                break;
            default:
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        if (data == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        ByteArrayResource resource = new ByteArrayResource(data);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + name + "\"")
                .contentType(org.springframework.http.MediaType.parseMediaType(contentType))
                .contentLength(data.length)
                .body(resource);
    }

    @DeleteMapping("/delete/{id}/hostelUser_Images")
    public ResponseEntity<String> deleteHostelUserImages(@PathVariable Long id) {
        boolean deleted = hostelUserImagesService.deleteHostelUserImages(id);
        if (deleted) {
            return ResponseEntity.ok("HostelUserImages deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("HostelUserImages not found with ID: " + id);
        }
    }
}
