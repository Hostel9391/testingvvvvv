package com.bliss.www.controler;

import com.bliss.www.service.AadhaarService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/aadhaar")
public class AadhaarController {

    private final AadhaarService aadhaarService;

    public AadhaarController(AadhaarService aadhaarService) {
        this.aadhaarService = aadhaarService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile front,
                                         @RequestParam MultipartFile back,
                                         @RequestParam String userId) throws Exception {
        if (front.isEmpty() || back.isEmpty()) {
            return ResponseEntity.badRequest().body("Both images are required");
        }

        aadhaarService.saveEncryptedFiles(front, back, userId);
        return ResponseEntity.ok("Encrypted Aadhaar images saved for user: " + userId);
    }

    @GetMapping("/front/{userId}")
    public ResponseEntity<byte[]> downloadFront(@PathVariable String userId) throws Exception {
        byte[] data = aadhaarService.getDecryptedFrontImage(userId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"aadhaar_front.jpg\"")
                .body(data);
    }

    @GetMapping("/back/{userId}")
    public ResponseEntity<byte[]> downloadBack(@PathVariable String userId) throws Exception {
        byte[] data = aadhaarService.getDecryptedBackImage(userId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"aadhaar_back.jpg\"")
                .body(data);
    }
}
