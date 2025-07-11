 package com.bliss.www.controler;

import java.io.IOException;
import java.util.List;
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

import com.bliss.www.model.HostelUser;
import com.bliss.www.service.HostelUserService;

@CrossOrigin(origins = "https://hostelmobileuserapp.netlify.app/")
@RestController
@RequestMapping("/api/hostelusers")
public class HostelUserController {

    @Autowired
    private HostelUserService hostelUserService;

    @PostMapping("/upload-hostelUser")
    public HostelUser uploadHostelUserWithImages(
            @RequestParam int hostelId,
            @RequestParam String dateOfJoining,
            @RequestParam String roomNumber,
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String dateOfBirth,
            @RequestParam Integer age,
            @RequestParam String aadhaarNumber,
            @RequestParam String address,
            @RequestParam String candidateMobileNumber,
            @RequestParam String parentMobileNumber,
            @RequestParam String purposeOfJoining,
            @RequestParam Boolean vehicle,
            @RequestParam String vehicleNumber,
            @RequestParam Boolean termsConditions,
            @RequestParam String nextFeeDate,
            @RequestParam String paymentCompleted,
            @RequestParam String feeAmount,
            @RequestParam String vacatedFromHostel,
            @RequestParam String role,
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String hostelname,
            @RequestParam String createdDate,
            @RequestParam String did,
            @RequestParam(required = false) MultipartFile profileImage,
            @RequestParam(required = false) MultipartFile aadharFrontImage,
            @RequestParam(required = false) MultipartFile aadharBackImage
    ) throws IOException {
        return hostelUserService.saveHostelUserWithImages(
                hostelId, dateOfJoining, roomNumber, firstName, lastName, dateOfBirth, age,
                aadhaarNumber, address, candidateMobileNumber, parentMobileNumber, purposeOfJoining,
                vehicle, vehicleNumber, termsConditions, nextFeeDate, paymentCompleted, feeAmount,
                vacatedFromHostel, role, username, email, password, hostelname, createdDate, did,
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

    @PutMapping("/{id}")
    public HostelUser updateHostelUser(@PathVariable Long id, @RequestBody HostelUser updatedUser) {
        return hostelUserService.updateHostelUser(id, updatedUser);
    }

    @DeleteMapping("/{id}")
    public String deleteHostelUser(@PathVariable Long id) {
        hostelUserService.deleteHostelUser(id);
        return "HostelUser with ID " + id + " deleted successfully.";
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password) {
        try {
            Optional<HostelUser>  user = hostelUserService.login(username, password);
            if (user.isPresent()) {
                return ResponseEntity.ok(user.get());
            } else {
                return ResponseEntity.status(401).body("Invalid username, password, or role not authorized");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}
