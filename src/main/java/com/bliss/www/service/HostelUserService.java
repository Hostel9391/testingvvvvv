package com.bliss.www.service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.SecureRandom;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.dto.HostelUserDTO;
import com.bliss.www.dto.HostelUserUpdateDTO;
import com.bliss.www.dto.PasswordChangeRequest;
import com.bliss.www.model.HostelUser;
import com.bliss.www.repository.HostelUserRepository;

import jakarta.transaction.Transactional;

@Service
public class HostelUserService {

    @Autowired
    private HostelUserRepository hostelUserRepository1;
    
    @Autowired
    private EmailService emailService;
 


    public List<HostelUser> getAllHostelUsers() {
        return hostelUserRepository1.findAll();
    }

    public Optional<HostelUser> getHostelUserById(Long id) {
        return hostelUserRepository1.findById(id);
    }

    public List<HostelUser> getUsersByHostelId(int hostelId) {
        return hostelUserRepository1.findByHostelId(hostelId);
    }
    public List<HostelUser> getApprovedNonVacatedUsersByHostelId(int hostelId) {
        return hostelUserRepository1.findByHostelIdAndIsVacatedFalseAndIsApprovedTrue(hostelId);
    }


    public HostelUser updateHostelUser(Long id, HostelUser updatedUser) {
        return hostelUserRepository1.findById(id).map(user -> {
            updatedUser.setId(id);
            return hostelUserRepository1.save(updatedUser);
        }).orElseThrow(() -> new RuntimeException("HostelUser not found with ID: " + id));
    }
    
    public HostelUser updateHostelUser(Long id, HostelUserUpdateDTO dto) {
        HostelUser user = hostelUserRepository1.findById(id)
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

        return hostelUserRepository1.save(user);
    }
    
    public HostelUser updateIsApproved(Long id, Boolean isApproved) {
        HostelUser user = hostelUserRepository1.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        user.setIsApproved(isApproved);
        return hostelUserRepository1.save(user);
    }


    public void deleteHostelUser(Long id) {
        HostelUser hostelUser = hostelUserRepository1.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        hostelUser.setIsVacated(true);
        hostelUserRepository1.save(hostelUser);
    }
    
    public void deleteHostelUserById(Long id) {
        if (!hostelUserRepository1.existsById(id)) {
            throw new RuntimeException("Hostel user with ID " + id + " not found");
        }
        hostelUserRepository1.deleteById(id);
    }
    
    
    public List<HostelUser> getVacatedUsersByHostelId(int hostelId) {
        return hostelUserRepository1.findByHostelIdAndIsVacatedTrueAndIsApprovedTrue(hostelId);
    }
    
    public List<HostelUser> getUnapprovedUsersByHostelId(int hostelId) {
        return hostelUserRepository1.findByHostelIdAndIsApprovedFalseAndIsVacatedFalse(hostelId);
    }
    @Transactional 
    public Optional<HostelUser> login(String username, String password) {
        return hostelUserRepository1.findByUsernameAndPassword(username, password);
    }
    
    public String resetPassword(String username, String email) {
        Optional<HostelUser> optionalUser = hostelUserRepository1.findByUsernameAndEmail(username, email);

        if (optionalUser.isEmpty()) {
            return "Invalid username or email.";
        }

        HostelUser user = optionalUser.get();
        String newPassword = generateRandomPassword(8); // plain password

        user.setPassword(newPassword); // ⚠️ storing plain password
        hostelUserRepository1.save(user);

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
        HostelUser user = hostelUserRepository1.findById(userId)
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

        hostelUserRepository1.save(user);
    }
    
    
    private static final String KEY = "1234567890123456"; // 16-byte key for AES
    private static final String ENCRYPTED_DIR = "aadhaar_encrypted_files";

    private final File encryptedDir;
    private final HostelUserRepository hostelUserRepository;

    public HostelUserService(HostelUserRepository hostelUserRepository) {
        this.hostelUserRepository1 = hostelUserRepository;
        this.encryptedDir = new File(ENCRYPTED_DIR);
		this.hostelUserRepository = null;
        if (!encryptedDir.exists()) {
            boolean created = encryptedDir.mkdirs();
            System.out.println("Created directory: " + created);
        }
    }

    public HostelUser saveAadhaarImages(HostelUser hostelUser2, MultipartFile aadhaarFront, MultipartFile aadhaarBack) throws Exception {
        HostelUser hostelUser = new HostelUser();

        // Map all fields from DTO to entity
        hostelUser.setHostelId(hostelUser2.getHostelId());
        hostelUser.setDateOfJoining(hostelUser2.getDateOfJoining());
        hostelUser.setRoomNumber(hostelUser2.getRoomNumber());
        hostelUser.setFirstName(hostelUser2.getFirstName());
        hostelUser.setLastName(hostelUser2.getLastName());
        hostelUser.setDateOfBirth(hostelUser2.getDateOfBirth());
        hostelUser.setAge(hostelUser2.getAge());
        hostelUser.setAadhaarNumber(hostelUser2.getAadhaarNumber());
        hostelUser.setAddress(hostelUser2.getAddress());
        hostelUser.setCandidateMobileNumber(hostelUser2.getCandidateMobileNumber());
        hostelUser.setParentMobileNumber(hostelUser2.getParentMobileNumber());
        hostelUser.setPurposeOfJoining(hostelUser2.getPurposeOfJoining());
        hostelUser.setVehicleNumber(hostelUser2.getVehicleNumber());
        hostelUser.setNextFeeDate(hostelUser2.getNextFeeDate());
        hostelUser.setPaymentCompleted(hostelUser2.getPaymentCompleted());
        hostelUser.setFeeAmount(hostelUser2.getFeeAmount());
        hostelUser.setEmail(hostelUser2.getEmail());
        hostelUser.setUsername(hostelUser2.getUsername());
        hostelUser.setPassword(hostelUser2.getPassword());
        hostelUser.setHostelname(hostelUser2.getHostelname());
        hostelUser.setCreatedDate(hostelUser2.getCreatedDate());
        hostelUser.setVehicle(hostelUser2.getVehicle());
        hostelUser.setTermsConditions(hostelUser2.getTermsConditions());
        hostelUser.setIsVacated(hostelUser2.getIsVacated() != null ? hostelUser2.getIsVacated() : false);
        hostelUser.setIsApproved(hostelUser2.getIsApproved() != null ? hostelUser2.getIsApproved() : false);

        // Set profile image bytes if available
        if (hostelUser2.getProfileImage() != null && hostelUser2.getProfileImage().length > 0) {
            hostelUser.setProfileImage(hostelUser2.getProfileImage());
        }

        // Encrypt and save Aadhaar images if files are present
        if (aadhaarFront != null && !aadhaarFront.isEmpty()) {
            String frontFileName = encryptAndSaveFile(aadhaarFront);
            hostelUser.setAadhaarFrontEncryptedFileName(frontFileName);
        }
        if (aadhaarBack != null && !aadhaarBack.isEmpty()) {
            String backFileName = encryptAndSaveFile(aadhaarBack);
            hostelUser.setAadhaarBackEncryptedFileName(backFileName);
        }

        // Save entity to DB
        HostelUser savedUser = hostelUserRepository1.save(hostelUser);
        System.out.println("Saved user with ID: " + savedUser.getId());

        return savedUser;
    }

    public String encryptAndSaveFile(MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or null");
        }

        byte[] encryptedBytes = encrypt(file.getBytes());
        String encryptedFileName = UUID.randomUUID().toString() + ".enc";
        File encryptedFile = new File(encryptedDir, encryptedFileName);

        try (FileOutputStream fos = new FileOutputStream(encryptedFile)) {
            fos.write(encryptedBytes);
        }

        System.out.println("Saved encrypted file: " + encryptedFile.getAbsolutePath());
        return encryptedFileName;
    }

    private byte[] encrypt(byte[] data) throws Exception {
        byte[] ivBytes = new byte[16];
        new SecureRandom().nextBytes(ivBytes);
        IvParameterSpec iv = new IvParameterSpec(ivBytes);
        SecretKeySpec skeySpec = new SecretKeySpec(KEY.getBytes(StandardCharsets.UTF_8), "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);

        byte[] encrypted = cipher.doFinal(data);

        // Prepend IV bytes to encrypted bytes for use during decryption
        ByteBuffer byteBuffer = ByteBuffer.allocate(ivBytes.length + encrypted.length);
        byteBuffer.put(ivBytes);
        byteBuffer.put(encrypted);

        return byteBuffer.array();
    }

    public byte[] decryptAadhaarImage(String encryptedFileName) throws Exception {
        File encryptedFile = new File(encryptedDir, encryptedFileName);
        if (!encryptedFile.exists()) {
            throw new IllegalArgumentException("Encrypted file not found: " + encryptedFileName);
        }

        byte[] fileBytes = Files.readAllBytes(encryptedFile.toPath());

        ByteBuffer byteBuffer = ByteBuffer.wrap(fileBytes);

        // Extract IV (first 16 bytes)
        byte[] ivBytes = new byte[16];
        byteBuffer.get(ivBytes);

        // Extract encrypted data (remaining bytes)
        byte[] encryptedBytes = new byte[byteBuffer.remaining()];
        byteBuffer.get(encryptedBytes);

        IvParameterSpec iv = new IvParameterSpec(ivBytes);
        SecretKeySpec skeySpec = new SecretKeySpec(KEY.getBytes(StandardCharsets.UTF_8), "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);

        return cipher.doFinal(encryptedBytes);
    }


    public HostelUser getUserById(Long id) throws Exception {
        return hostelUserRepository1.findById(id)
            .orElseThrow(() -> new Exception("HostelUser not found with id: " + id));
    }

    public HostelUser updateAadhaarImages(Long id, MultipartFile aadhaarFront, MultipartFile aadhaarBack) throws Exception {
        HostelUser user = hostelUserRepository1.findById(id)
                .orElseThrow(() -> new Exception("HostelUser not found with id: " + id));

        // Optional: delete old encrypted files if you want to clean up storage here

        if (aadhaarFront != null && !aadhaarFront.isEmpty()) {
            String frontFileName = encryptAndSaveFile(aadhaarFront);
            user.setAadhaarFrontEncryptedFileName(frontFileName);
        }

        if (aadhaarBack != null && !aadhaarBack.isEmpty()) {
            String backFileName = encryptAndSaveFile(aadhaarBack);
            user.setAadhaarBackEncryptedFileName(backFileName);
        }

        return hostelUserRepository1.save(user);
    }
    
    public void deleteHostelUser1(Long id) throws Exception {
        HostelUser user = hostelUserRepository1.findById(id)
                .orElseThrow(() -> new Exception("HostelUser not found with id: " + id));

        // Optionally delete encrypted files from storage
        deleteFileIfExists(user.getAadhaarFrontEncryptedFileName());
        deleteFileIfExists(user.getAadhaarBackEncryptedFileName());

        hostelUserRepository1.delete(user);
    }

    private void deleteFileIfExists(String encryptedFileName) {
        if (encryptedFileName == null) return;
        File file = new File(encryptedDir, encryptedFileName);
        if (file.exists()) {
            boolean deleted = file.delete();
            System.out.println("Deleted file " + encryptedFileName + ": " + deleted);
        }
    }
    
	
     
}