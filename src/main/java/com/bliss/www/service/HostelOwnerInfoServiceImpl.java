package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelOwnerInfo;
import com.bliss.www.repository.HostelOwnerInfoRepository;

@Service
public class HostelOwnerInfoServiceImpl implements HostelOwnerInfoService {

    @Autowired
    private HostelOwnerInfoRepository repository;

    @Override
    public HostelOwnerInfo saveHostel(HostelOwnerInfo hostel) {
        return repository.save(hostel);
    }

    @Override
    public List<HostelOwnerInfo> getAllHostels() {
        return repository.findAll();
    }

    @Override
    public HostelOwnerInfo getHostelById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void deleteHostel(Integer id) {
        Optional<HostelOwnerInfo> hostelOpt = repository.findById(id);
        hostelOpt.ifPresent(hostel -> {
            hostel.setIsDeleted(true); // Soft delete
            repository.save(hostel);
        });
    }
}