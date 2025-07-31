  package com.bliss.www.controler;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.HostelUserDTO;
import com.bliss.www.dto.HostelUserUpdateDTO;
import com.bliss.www.dto.PasswordChangeRequest;
import com.bliss.www.model.HostelUser;
import com.bliss.www.service.HostelUserService;

@RestController
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
@RequestMapping("/api/hostelusers")
public class HostelUserController {

    @Autowired
    private HostelUserService hostelUserService;

    @GetMapping("/all")
    public List<HostelUser> getAllHostelUsers() {
        return hostelUserService.getAllHostelUsers();
    }

    @GetMapping("/{id}")
    public Optional<HostelUser> getHostelUserById(@PathVariable Long id) {
        return hostelUserService.getHostelUserById(id);
    }

    @GetMapping("/by-hostel/{hostelId}")
    public List<HostelUser> getUsersByHostelId(@PathVariable int hostelId) {
        return hostelUserService.getUsersByHostelId(hostelId);
    }
    
    //TotalHostlers....code
    @GetMapping("/approved-nonvacated/by-hostel/{hostelId}")
    public List<HostelUser> getApprovedNonVacatedUsersByHostelId(@PathVariable int hostelId) {
        return hostelUserService.getApprovedNonVacatedUsersByHostelId(hostelId);
    }

    @PutMapping("/{id}")
    public HostelUser updateHostelUser(@PathVariable Long id, @RequestBody HostelUser updatedUser) {
        return hostelUserService.updateHostelUser(id, updatedUser);
    }
    
    @PutMapping("/updatepage/{id}")
    public ResponseEntity<HostelUser> updateUser(
            @PathVariable Long id,
            @RequestBody HostelUserUpdateDTO dto) {
        HostelUser updatedUser = hostelUserService.updateHostelUser(id, dto);
        return ResponseEntity.ok(updatedUser);
    }
    
    @PutMapping("/{id}/approval")
    public ResponseEntity<HostelUser> updateApprovalStatus(
            @PathVariable Long id, 
            @RequestBody Map<String, Boolean> approvalRequest) {

        Boolean isApproved = approvalRequest.get("isApproved");
        if (isApproved == null) {
            return ResponseEntity.badRequest().build();
        }

        HostelUser updatedUser = hostelUserService.updateIsApproved(id, isApproved);
        return ResponseEntity.ok(updatedUser);
    }
    
    //All candidates 
    @DeleteMapping("/{id}")
    public String deleteHostelUser(@PathVariable Long id) {
        hostelUserService.deleteHostelUser(id);
        return "HostelUser with ID " + id + " marked as vacated successfully.";
    }
    //vacated,Admission
    @DeleteMapping("/vacated/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        hostelUserService.deleteHostelUserById(id);
        return ResponseEntity.ok("User with ID " + id + " deleted successfully.");
    }
    //vacated....code
    @GetMapping("/vacated/by-hostel/{hostelId}")
    public List<HostelUser> getVacatedUsersByHostelId(@PathVariable int hostelId) {
        return hostelUserService.getVacatedUsersByHostelId(hostelId);
    }
    
    //AdmissionRequests....code
    @GetMapping("/unapproved/by-hostel/{hostelId}")
    public List<HostelUser> getUnapprovedUsersByHostelId(@PathVariable int hostelId) {
        return hostelUserService.getUnapprovedUsersByHostelId(hostelId);
    }
    @PostMapping("/loginUser")
    public ResponseEntity<?> loginHostelUser(@RequestParam String username, @RequestParam String password) {
        try {
            Optional<HostelUser> user = hostelUserService.login(username, password);
            if (user.isPresent()) {
                return ResponseEntity.ok(user.get());
            } else {
                return ResponseEntity.status(401).body("Invalid username or password");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
    
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String username, @RequestParam String email) {
        return hostelUserService.resetPassword(username, email);
    }
    
    @PostMapping("/{id}/change-password")
    public ResponseEntity<?> changePassword(@PathVariable Long id,
                                            @RequestBody PasswordChangeRequest request) {
        try {
            hostelUserService.changePassword(id, request);
            return ResponseEntity.ok("Password changed successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    
     
     // post AadharIMges
    @PostMapping("/uploadAadhaarImages")
    public ResponseEntity<?> uploadAadhaarImages(@ModelAttribute HostelUserDTO dto) {
        try {
            HostelUser hostelUser = new HostelUser();

            // Map all fields from DTO to entity
            hostelUser.setHostelId(dto.getHostelId());
            hostelUser.setDateOfJoining(dto.getDateOfJoining());
            hostelUser.setRoomNumber(dto.getRoomNumber());
            hostelUser.setFirstName(dto.getFirstName());
            hostelUser.setLastName(dto.getLastName());
            hostelUser.setDateOfBirth(dto.getDateOfBirth());
            hostelUser.setAge(dto.getAge());
            hostelUser.setAadhaarNumber(dto.getAadhaarNumber());
            hostelUser.setAddress(dto.getAddress());
            hostelUser.setCandidateMobileNumber(dto.getCandidateMobileNumber());
            hostelUser.setParentMobileNumber(dto.getParentMobileNumber());
            hostelUser.setPurposeOfJoining(dto.getPurposeOfJoining());
            hostelUser.setVehicleNumber(dto.getVehicleNumber());
            hostelUser.setNextFeeDate(dto.getNextFeeDate());
            hostelUser.setPaymentCompleted(dto.getPaymentCompleted());
            hostelUser.setFeeAmount(dto.getFeeAmount());
            hostelUser.setEmail(dto.getEmail());
            hostelUser.setUsername(dto.getUsername());
            hostelUser.setPassword(dto.getPassword());
            hostelUser.setHostelname(dto.getHostelname());
            hostelUser.setCreatedDate(dto.getCreatedDate());
            hostelUser.setVehicle(dto.getVehicle());
            hostelUser.setTermsConditions(dto.getTermsConditions());
            hostelUser.setIsVacated(dto.getIsVacated() != null ? dto.getIsVacated() : false);
            hostelUser.setIsApproved(dto.getIsApproved() != null ? dto.getIsApproved() : false);

            // Save profile image bytes if provided
            if (dto.getProfileImage() != null && !dto.getProfileImage().isEmpty()) {
                hostelUser.setProfileImage(dto.getProfileImage().getBytes());
            }

            // Now call your service that saves the user and stores aadhaar images
            HostelUser savedUser = hostelUserService.saveAadhaarImages(hostelUser, dto.getAadhaarFront(), dto.getAadhaarBack());

            Map<String, Object> response = new HashMap<>();
            response.put("id", savedUser.getId());
            response.put("aadhaarFrontEncryptedFileName", savedUser.getAadhaarFrontEncryptedFileName());
            response.put("aadhaarBackEncryptedFileName", savedUser.getAadhaarBackEncryptedFileName());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error saving Aadhaar images: " + e.getMessage());
        }
    }

    
    //get AadharImages
    @GetMapping("/{id}/downloadAadhaar")
    public ResponseEntity<byte[]> downloadAadhaarImage(
            @PathVariable Long id,
            @RequestParam String side  // "front" or "back"
    ) {
        try {
            HostelUser user = hostelUserService.getUserById(id);

            String encryptedFileName;
            String originalFileName;

            if ("front".equalsIgnoreCase(side)) {
                encryptedFileName = user.getAadhaarFrontEncryptedFileName();
                originalFileName = "aadhaar_front.jpg"; // or get original name if saved somewhere
            } else if ("back".equalsIgnoreCase(side)) {
                encryptedFileName = user.getAadhaarBackEncryptedFileName();
                originalFileName = "aadhaar_back.jpg";
            } else {
                return ResponseEntity.badRequest().body(null);
            }

            byte[] decryptedBytes = hostelUserService.decryptAadhaarImage(encryptedFileName);

            String contentType = "image/jpeg"; // adjust if you have different formats

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + originalFileName + "\"")
                    .header("Content-Type", contentType)
                    .body(decryptedBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(404).body(null);
        }
    }

    //downloading Aadhar images
    @GetMapping("/{id}/downloadAadhaarZip")
    public ResponseEntity<byte[]> downloadAadhaarZip(@PathVariable Long id) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ZipOutputStream zos = new ZipOutputStream(baos)) {

            HostelUser user = hostelUserService.getUserById(id);

            // Decrypt front image and add to zip
            byte[] frontBytes = hostelUserService.decryptAadhaarImage(user.getAadhaarFrontEncryptedFileName());
            ZipEntry frontEntry = new ZipEntry("aadhaar_front.jpg");
            zos.putNextEntry(frontEntry);
            zos.write(frontBytes);
            zos.closeEntry();

            // Decrypt back image and add to zip
            byte[] backBytes = hostelUserService.decryptAadhaarImage(user.getAadhaarBackEncryptedFileName());
            ZipEntry backEntry = new ZipEntry("aadhaar_back.jpg");
            zos.putNextEntry(backEntry);
            zos.write(backBytes);
            zos.closeEntry();

            zos.finish();

            byte[] zipBytes = baos.toByteArray();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"aadhaar_images.zip\"")
                    .header("Content-Type", "application/zip")
                    .body(zipBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }


    //update Aadhar images
    @PutMapping("/{id}/updateAadhaarImages")
    public ResponseEntity<?> updateAadhaarImages(
            @PathVariable Long id,
            @RequestParam(value = "aadhaarFront", required = false) MultipartFile aadhaarFront,
            @RequestParam(value = "aadhaarBack", required = false) MultipartFile aadhaarBack) {
        try {
            HostelUser updatedUser = hostelUserService.updateAadhaarImages(id, aadhaarFront, aadhaarBack);

            Map<String, Object> response = new HashMap<>();
            response.put("id", updatedUser.getId());
            response.put("aadhaarFrontEncryptedFileName", updatedUser.getAadhaarFrontEncryptedFileName());
            response.put("aadhaarBackEncryptedFileName", updatedUser.getAadhaarBackEncryptedFileName());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating Aadhaar images: " + e.getMessage());
        }
    }
    
//    //delete Aadhar images
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteHostelUser1(@PathVariable Long id) {
//        try {
//            hostelUserService.deleteHostelUser(id);
//            return ResponseEntity.ok("HostelUser with id " + id + " deleted successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error deleting user: " + e.getMessage());
//        }
//    }
     
}