package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelUser;
import com.bliss.www.repository.HostelUserRepository;

@Service
public class HostelUserService {

    @Autowired
    private HostelUserRepository hostelUserRepository;

    public HostelUser saveHostelUser(
            int hostelId, String dateOfJoining, int roomNumber, String firstName, String lastName,
            String dateOfBirth, Integer age, String aadhaarNumber, String address, String candidateMobileNumber,
            String parentMobileNumber, String purposeOfJoining, String vehicleNumber, String nextFeeDate,
            String paymentCompleted, String feeAmount, String email, String password, String hostelname,
            String createdDate, Boolean vehicle, Boolean termsConditions,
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
        hostelUser.setPassword(password);
        hostelUser.setHostelname(hostelname);
        hostelUser.setCreatedDate(createdDate);
        hostelUser.setVehicle(vehicle);
        hostelUser.setTermsConditions(termsConditions);
        hostelUser.setIsVacated(false);
        hostelUser.setIsApproved(false);

        // Store raw image bytes without encryption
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

    public void deleteHostelUser(Long id) {
        hostelUserRepository.deleteById(id);
    }
    
    public List<HostelUser> getVacatedUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelIdAndIsVacatedTrue(hostelId);
    }
    
    public List<HostelUser> getUnapprovedUsersByHostelId(int hostelId) {
        return hostelUserRepository.findByHostelIdAndIsApprovedFalse(hostelId);
    }
}
