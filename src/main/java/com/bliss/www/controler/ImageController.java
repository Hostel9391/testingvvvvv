package com.bliss.www.controler;

 

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.UploadedImage;
import com.bliss.www.service.ImageService;

@RestController
@RequestMapping("/api/imageshhhhhhh")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }

            String fileName = file.getOriginalFilename();
            if (fileName == null || !(fileName.endsWith(".jpg") || fileName.endsWith(".jpeg") || fileName.endsWith(".png"))) {
                return ResponseEntity.badRequest().body("Only JPG, JPEG, PNG files are allowed");
            }

            UploadedImage savedImage = imageService.encryptAndSave(file);
            return ResponseEntity.ok(savedImage);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error during file upload and encryption");
        }
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadDecryptedImage(@PathVariable Long id) {
        try {
            UploadedImage img = imageService.getImageById(id);
            byte[] decryptedBytes = imageService.decryptImage(img.getEncryptedFileName());

            // Guess content type by original file extension
            String contentType = "application/octet-stream";
            String originalName = img.getOriginalFileName().toLowerCase();
            if (originalName.endsWith(".png")) contentType = "image/png";
            else if (originalName.endsWith(".jpg") || originalName.endsWith(".jpeg")) contentType = "image/jpeg";

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + img.getOriginalFileName() + "\"")
                    .header("Content-Type", contentType)
                    .body(decryptedBytes);

        } catch (Exception e) {
            return ResponseEntity.status(404).body(null);
        }
    }
    
}
