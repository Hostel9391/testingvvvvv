package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelUser;
import com.bliss.www.repository.HostelUserRepository;

@Service
public class HostelUserService {

    @Autowired
    private HostelUserRepository hostelUserRepository;
    
    

    public HostelUser saveHostelUserWithImages(
            int hostelId, String dateOfJoining, String roomNumber, String firstName, String lastName,
            String dateOfBirth, Integer age, String aadhaarNumber, String address, String candidateMobileNumber,
            String parentMobileNumber, String purposeOfJoining, Boolean vehicle, String vehicleNumber,
            Boolean termsConditions, String nextFeeDate, String paymentCompleted, String feeAmount,
            String vacatedFromHostel, String role, String username, String email, String password,
            String hostelname, String createdDate, String did, MultipartFile profileImage,
            MultipartFile aadharFrontImage, MultipartFile aadharBackImage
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
        hostelUser.setVehicle(vehicle);
        hostelUser.setVehicleNumber(vehicleNumber);
        hostelUser.setTermsConditions(termsConditions);
        hostelUser.setNextFeeDate(nextFeeDate);
        hostelUser.setPaymentCompleted(paymentCompleted);
        hostelUser.setFeeAmount(feeAmount);
        hostelUser.setVacatedFromHostel(vacatedFromHostel);
        hostelUser.setRole(role);
        hostelUser.setUsername(username);
        hostelUser.setEmail(email);
        hostelUser.setPassword(password);
        hostelUser.setHostelname(hostelname);
        hostelUser.setCreatedDate(createdDate);
        hostelUser.setDid(did);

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

    public List<HostelUser> getAllHostelUsers1() {
        return hostelUserRepository.findAll();
    }

    public Optional<HostelUser> getHostelUserById1(Long id) {
        return hostelUserRepository.findById(id);
    }

    public HostelUser updateHostelUser1(Long id, HostelUser updatedUser) {
        return hostelUserRepository.findById(id).map(user -> {
            updatedUser.setId(id);
            return hostelUserRepository.save(updatedUser);
        }).orElseThrow(() -> new RuntimeException("HostelUser not found with ID: " + id));
    }

    public void deleteHostelUser1(Long id) {
        hostelUserRepository.deleteById(id);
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

    public HostelUser updateHostelUser(Long id, HostelUser updatedUser) {
        return hostelUserRepository.findById(id).map(user -> {
            updatedUser.setId(id);
            return hostelUserRepository.save(updatedUser);
        }).orElseThrow(() -> new RuntimeException("HostelUser not found with ID: " + id));
    }

    public void deleteHostelUser(Long id) {
        hostelUserRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<HostelUser> login(String username, String password) {
        Optional<HostelUser> userOpt = hostelUserRepository.findByUsernameAndPassword(username, password);
        if (userOpt.isPresent()) {
            HostelUser  user = userOpt.get();
            if ("2".equals(user.getRole())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}
