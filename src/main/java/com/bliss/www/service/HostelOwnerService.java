package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.repository.HostelOwnerRepository;

@Service
public class HostelOwnerService {

    @Autowired
    private HostelOwnerRepository repository;

    public HostelOwner createOwner(HostelOwner owner) {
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
            owner.setIsDeleted(newOwner.getIsDeleted());
            return repository.save(owner);
        }).orElse(null);
    }

    public void deleteOwner(Integer id) {
        repository.deleteById(id);
    }
    
    public HostelOwner uploadImages(Integer id, MultipartFile profileImage,
                                    MultipartFile aadharFrontImage,
                                    MultipartFile aadharBackImage) throws IOException {
        HostelOwner owner = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("HostelOwner not found with ID: " + id));

        if (profileImage != null) owner.setProfileImage(profileImage.getBytes());
        if (aadharFrontImage != null) owner.setAadharFrontImage(aadharFrontImage.getBytes());
        if (aadharBackImage != null) owner.setAadharBackImage(aadharBackImage.getBytes());

        return repository.save(owner);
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
}