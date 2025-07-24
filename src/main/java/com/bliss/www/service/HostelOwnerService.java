package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.PasswordChangeRequest;
import com.bliss.www.model.HostelOwner;
import com.bliss.www.repository.HostelOwnerRepository;

import jakarta.mail.MessagingException;

@Service
public class HostelOwnerService {

    @Autowired
    private HostelOwnerRepository repository;

    @Autowired
    private EmailService emailService;

    public HostelOwner saveOwnerWithImages(
            String firstName, String lastName, Long phoneNumber, String email,
            String permanentAddress, String username, String password, String role,
            MultipartFile profileImage, MultipartFile aadharFrontImage, MultipartFile aadharBackImage
    ) throws IOException {

        HostelOwner owner = new HostelOwner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        owner.setPhoneNumber(phoneNumber);
        owner.setEmail(email);
        owner.setPermanentAddress(permanentAddress);
        owner.setUsername(username);
        owner.setPassword(password); // In production, hash the password
        owner.setRole(role);

        if (profileImage != null && !profileImage.isEmpty()) {
            owner.setProfileImage(profileImage.getBytes());
        }
        if (aadharFrontImage != null && !aadharFrontImage.isEmpty()) {
            owner.setAadharFrontImage(aadharFrontImage.getBytes());
        }
        if (aadharBackImage != null && !aadharBackImage.isEmpty()) {
            owner.setAadharBackImage(aadharBackImage.getBytes());
        }

        HostelOwner savedOwner = repository.save(owner);

        try {
            emailService.sendOwnerDetailsWithImages(savedOwner);
        } catch (MessagingException e) {
            e.printStackTrace(); // Optional: log this instead
        }

        return savedOwner;
    }

    public List<HostelOwner> getAllOwners() {
        return repository.findAll();
    }

    public Optional<HostelOwner> getOwnerById(Long id) {
        return repository.findById(id);
    }

    public HostelOwner updateOwner(Long id, HostelOwner newOwner) {
        return repository.findById(id).map(owner -> {
            owner.setFirstName(newOwner.getFirstName());
            owner.setLastName(newOwner.getLastName());
            owner.setPhoneNumber(newOwner.getPhoneNumber());
            owner.setEmail(newOwner.getEmail());
            owner.setPermanentAddress(newOwner.getPermanentAddress());
            owner.setUsername(newOwner.getUsername());
            owner.setPassword(newOwner.getPassword()); // Again: hash in production
            owner.setRole(newOwner.getRole());
            owner.setIsDeleted(newOwner.getIsDeleted());
            return repository.save(owner);
        }).orElse(null);
    }

    public void deleteOwner(Long id) {
        repository.deleteById(id);
    }

    public byte[] getProfileImage(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getProfileImage();
    }

    public byte[] getAadharFrontImage(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getAadharFrontImage();
    }

    public byte[] getAadharBackImage(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getAadharBackImage();
    }

    @Transactional(readOnly = true)
    public Optional<HostelOwner> login(String username, String password) {
        return repository.findByUsernameAndPasswordAndIsDeletedFalse(username, password);
    }
    
    public String resetPassword(String username, String email) {
        Optional<HostelOwner> optionalOwner = repository.findByUsernameAndEmail(username, email);

        if (optionalOwner .isEmpty()) {
            return "Invalid username or email.";
        }

        HostelOwner  owner = optionalOwner .get();
        String newPassword = generateRandomPassword(8); // plain password

        owner.setPassword(newPassword); // ⚠️ storing plain password
        repository.save(owner);

        String message = "Hi " + owner.getFirstName() + ",\n\n"
                + "Your password has been reset.\n"
                + "New Password: " + newPassword + "\n\n"
                + "Please login and change it after use.\n\n"
                + "Regards,\nHostel Management";

        emailService.sendEmail(owner.getEmail(), "Password Reset", message);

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
    
    public void changePassword(Long id, PasswordChangeRequest request) {
        HostelOwner owner = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Hostel owner not found"));

        // Check if current password matches
        if (!owner.getPassword().equals(request.getCurrentPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        // Check if new password and confirm password match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("New password and confirm password do not match");
        }

        // Save new password (plain text)
        owner.setPassword(request.getNewPassword());
        repository.save(owner);
    }

    
}
