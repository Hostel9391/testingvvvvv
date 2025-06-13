package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}