package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.repository.HostelOwnerRepository;

import org.springframework.transaction.annotation.Transactional;
@Service
public class HostelOwnerService {

    @Autowired
    private HostelOwnerRepository repository;

    public HostelOwner saveOwnerWithImages(String firstName, String lastName, Long phoneNumber, String email,
                                           String permanentAddress, String username, String password, String role,
                                           MultipartFile profileImage, MultipartFile aadharFrontImage,
                                           MultipartFile aadharBackImage) throws IOException {
        HostelOwner owner = new HostelOwner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        owner.setPhoneNumber(phoneNumber);
        owner.setEmail(email);
        owner.setPermanentAddress(permanentAddress);
        owner.setUsername(username);
        owner.setPassword(password);
        owner.setRole(role);

        if (profileImage != null && !profileImage.isEmpty())
            owner.setProfileImage(profileImage.getBytes());
        if (aadharFrontImage != null && !aadharFrontImage.isEmpty())
            owner.setAadharFrontImage(aadharFrontImage.getBytes());
        if (aadharBackImage != null && !aadharBackImage.isEmpty())
            owner.setAadharBackImage(aadharBackImage.getBytes());

        return repository.save(owner);
    }

    public List<HostelOwner> getAllOwners() {
        return repository.findAll();
    }

    public Optional<HostelOwner> getOwnerById(Integer id) {
        return repository.findById(id);
    }

    public HostelOwner updateOwner(Integer id, HostelOwner newOwner) {
        return repository.findById(id).map(owner -> {
            owner.setFirstName(newOwner.getFirstName());
            owner.setLastName(newOwner.getLastName());
            owner.setPhoneNumber(newOwner.getPhoneNumber());
            owner.setEmail(newOwner.getEmail());
            owner.setPermanentAddress(newOwner.getPermanentAddress());
            owner.setUsername(newOwner.getUsername());
            owner.setPassword(newOwner.getPassword());
            owner.setRole(newOwner.getRole());
            owner.setIsDeleted(newOwner.getIsDeleted());
            return repository.save(owner);
        }).orElse(null);
    }

    public void deleteOwner(Integer id) {
        repository.deleteById(id);
    }

    public byte[] getProfileImage(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getProfileImage();
    }

    public byte[] getAadharFrontImage(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getAadharFrontImage();
    }

    public byte[] getAadharBackImage(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found"))
                .getAadharBackImage();
    }
    @Transactional(readOnly = true)
    public Optional<HostelOwner> login(String username, String password) {
        Optional<HostelOwner> ownerOpt = repository.findByUsernameAndPasswordAndIsDeletedFalse(username, password);
        if (ownerOpt.isPresent()) {
            HostelOwner owner = ownerOpt.get();
            if ("1".equals(owner.getRole())) {
                return Optional.of(owner);
            }
        }
        return Optional.empty();
    }
}
