  package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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

    @PostMapping("/upload")
    public HostelUser uploadHostelUser(
            @RequestParam int hostelId,
            @RequestParam String dateOfJoining,
            @RequestParam int roomNumber,
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String dateOfBirth,
            @RequestParam Integer age,
            @RequestParam String aadhaarNumber,
            @RequestParam String address,
            @RequestParam String candidateMobileNumber,
            @RequestParam String parentMobileNumber,
            @RequestParam String purposeOfJoining,
            @RequestParam String vehicleNumber,
            @RequestParam String nextFeeDate,
            @RequestParam String paymentCompleted,
            @RequestParam String feeAmount,
            @RequestParam String email,
            @RequestParam String username, // ✅ Make sure this is here
            @RequestParam String password,
            @RequestParam String hostelname,
            @RequestParam String createdDate,
            @RequestParam Boolean vehicle,
            @RequestParam Boolean termsConditions,
            @RequestParam(required = false) MultipartFile profileImage,
            @RequestParam(required = false) MultipartFile aadharFrontImage,
            @RequestParam(required = false) MultipartFile aadharBackImage
    ) throws IOException {
        return hostelUserService.saveHostelUser(
                hostelId, dateOfJoining, roomNumber, firstName, lastName, dateOfBirth, age,
                aadhaarNumber, address, candidateMobileNumber, parentMobileNumber, purposeOfJoining,
                vehicleNumber, nextFeeDate, paymentCompleted, feeAmount, email, username, password,
                hostelname, createdDate, vehicle, termsConditions,
                profileImage, aadharFrontImage, aadharBackImage
        );
    }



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
    
}