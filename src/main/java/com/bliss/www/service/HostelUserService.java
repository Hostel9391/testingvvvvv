package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.HostelUserUpdateDTO;
import com.bliss.www.dto.PasswordChangeRequest;
import com.bliss.www.model.HostelUser;
import com.bliss.www.repository.HostelUserRepository;

import jakarta.transaction.Transactional;

@Service
public class HostelUserService {

    @Autowired
    private HostelUserRepository hostelUserRepository;
    
    @Autowired
    private EmailService emailService;

    public HostelUser saveHostelUser(
            int hostelId, String dateOfJoining, int roomNumber, String firstName, String lastName,
            String dateOfBirth, Integer age, String aadhaarNumber, String address, String candidateMobileNumber,
            String parentMobileNumber, String purposeOfJoining, String vehicleNumber, String nextFeeDate,
            String paymentCompleted, String feeAmount, String email, String username, String password,
            String hostelname, String createdDate, Boolean vehicle, Boolean termsConditions,
            MultipartFile profileImage, MultipartFile aadharFrontImage, MultipartFile aadharBackImage
    ) throws IOException {

        HostelUser hostelUser = new HostelUser();
        hostelUser.setHostelId(hostelId);
        hostelUser.setDateOfJoining(dateOfJoining);
        hostelUser.setRoomNumber(roomNumber);
        hostelUser.setFirstName(firstName);
        hostelUser.setLastName(lastName);
        hostelUser.setDateOfBirth(dateOfBirth);
        hostelUser.setAge(age);
        hostelUser.setAadhaarNumber(aadhaarNumber);
        hostelUser.setAddress(address);
        hostelUser.setCandidateMobileNumber(candidateMobileNumber);
        hostelUser.setParentMobileNumber(parentMobileNumber);
        hostelUser.setPurposeOfJoining(purposeOfJoining);
        hostelUser.setVehicleNumber(vehicleNumber);
        hostelUser.setNextFeeDate(nextFeeDate);
        hostelUser.setPaymentCompleted(paymentCompleted);
        hostelUser.setFeeAmount(feeAmount);
        hostelUser.setEmail(email);
        hostelUser.setUsername(username); // ✅ This was missing
        hostelUser.setPassword(password);
        hostelUser.setHostelname(hostelname);
        hostelUser.setCreatedDate(createdDate);
        hostelUser.setVehicle(vehicle);
        hostelUser.setTermsConditions(termsConditions);
        hostelUser.setIsVacated(false);
        hostelUser.setIsApproved(false);

        if (profileImage != null && !profileImage.isEmpty()) {
            hostelUser.setProfileImage(profileImage.getBytes());
        }
        if (aadharFrontImage != null && !aadharFrontImage.isEmpty()) {
            hostelUser.setAadharFrontImage(aadharFrontImage.getBytes());
        }
        if (aadharBackImage != null && !aadharBackImage.isEmpty()) {
            hostelUser.setAadharBackImage(aadharBackImage.getBytes());
        }

        return hostelUserRepository.save(hostelUser);
    }


    public HostelUser updateHostelUserImages(Long userId, MultipartFile aadharFrontImage, MultipartFile aadharBackImage, MultipartFile profileImage) throws IOException {
        HostelUser user = hostelUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Update images directly without encryption
        if (aadharFrontImage != null && !aadharFrontImage.isEmpty()) {
            user.setAadharFrontImage(aadharFrontImage.getBytes());
        }
        if (aadharBackImage != null && !aadharBackImage.isEmpty()) {
            user.setAadharBackImage(aadharBackImage.getBytes());
        }
        if (profileImage != null && !profileImage.isEmpty()) {
            user.setProfileImage(profileImage.getBytes());
        }

        return hostelUserRepository.save(user);
    }



    public List<HostelUser> getAllHostelUsers() {
        return hostelUserRepository.findAll();
    }

    public Optional<HostelUser> getHostelUserById(Long id) {
        return hostelUserRepository.findById(id);
    }

    public List<HostelUser> getUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelId(hostelId);
    }
    public List<HostelUser> getApprovedNonVacatedUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelIdAndIsVacatedFalseAndIsApprovedTrue(hostelId);
    }


    public HostelUser updateHostelUser(Long id, HostelUser updatedUser) {
        return hostelUserRepository.findById(id).map(user -> {
            updatedUser.setId(id);
            return hostelUserRepository.save(updatedUser);
        }).orElseThrow(() -> new RuntimeException("HostelUser not found with ID: " + id));
    }
    
    public HostelUser updateHostelUser(Long id, HostelUserUpdateDTO dto) {
        HostelUser user = hostelUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Update only allowed fields
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setRoomNumber(dto.getRoomNumber());
        user.setDateOfBirth(dto.getDateOfBirth());
        user.setDateOfJoining(dto.getDateOfJoining());
        user.setAge(dto.getAge());
        user.setAadhaarNumber(dto.getAadhaarNumber());
        user.setAddress(dto.getAddress());
        user.setCandidateMobileNumber(dto.getCandidateMobileNumber());
        user.setParentMobileNumber(dto.getParentMobileNumber());
        user.setPurposeOfJoining(dto.getPurposeOfJoining());
        user.setNextFeeDate(dto.getNextFeeDate());
        user.setFeeAmount(dto.getFeeAmount());
        user.setPaymentCompleted(dto.getPaymentCompleted());
        user.setVehicleNumber(dto.getVehicleNumber());

        return hostelUserRepository.save(user);
    }
    
    public HostelUser updateIsApproved(Long id, Boolean isApproved) {
        HostelUser user = hostelUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        user.setIsApproved(isApproved);
        return hostelUserRepository.save(user);
    }


    public void deleteHostelUser(Long id) {
        HostelUser hostelUser = hostelUserRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        hostelUser.setIsVacated(true);
        hostelUserRepository.save(hostelUser);
    }
    
    public void deleteHostelUserById(Long id) {
        if (!hostelUserRepository.existsById(id)) {
            throw new RuntimeException("Hostel user with ID " + id + " not found");
        }
        hostelUserRepository.deleteById(id);
    }
    
    
    public List<HostelUser> getVacatedUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelIdAndIsVacatedTrueAndIsApprovedTrue(hostelId);
    }
    
    public List<HostelUser> getUnapprovedUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelIdAndIsApprovedFalseAndIsVacatedFalse(hostelId);
    }
    @Transactional 
    public Optional<HostelUser> login(String username, String password) {
        return hostelUserRepository.findByUsernameAndPassword(username, password);
    }
    
    public String resetPassword(String username, String email) {
        Optional<HostelUser> optionalUser = hostelUserRepository.findByUsernameAndEmail(username, email);

        if (optionalUser.isEmpty()) {
            return "Invalid username or email.";
        }

        HostelUser user = optionalUser.get();
        String newPassword = generateRandomPassword(8); // plain password

        user.setPassword(newPassword); // ⚠️ storing plain password
        hostelUserRepository.save(user);

        String message = "Hi " + user.getFirstName() + ",\n\n"
                + "Your password has been reset.\n"
                + "New Password: " + newPassword + "\n\n"
                + "Please login and change it after use.\n\n"
                + "Regards,\nHostel Management";

        emailService.sendEmail(user.getEmail(), "Password Reset", message);

        return "Password reset and sent to email.";
    }

    private String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";
        StringBuilder sb = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    public void changePassword(Long userId, PasswordChangeRequest request) {
        HostelUser user = hostelUserRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if current password matches
        if (!user.getPassword().equals(request.getCurrentPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        // Check if new password and confirm password match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("New password and confirm password do not match");
        }

        // Update password as plain string
        user.setPassword(request.getNewPassword());

        hostelUserRepository.save(user);
    }
}