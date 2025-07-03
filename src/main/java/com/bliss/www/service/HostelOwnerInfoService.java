package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelOwnerInfo;
import com.bliss.www.repository.HostelOwnerInfoRepository;

@Service
public class HostelOwnerInfoService {

    @Autowired
    private HostelOwnerInfoRepository repository;

    public HostelOwnerInfo save(HostelOwnerInfo info) {
        return repository.save(info);
    }

    public List<HostelOwnerInfo> getAll() {
        return repository.findAll();
    }

    public Optional<HostelOwnerInfo> getById(Integer id) {
        return repository.findById(id);
    }

    public List<HostelOwnerInfo> getByHostelOwnerId(Integer hostelOwnerId) {
        return repository.findByHostelOwnerId(hostelOwnerId);
    }

    public HostelOwnerInfo update(Integer id, HostelOwnerInfo updatedInfo) {
        return repository.findById(id).map(info -> {
            info.setHostelOwnerId(updatedInfo.getHostelOwnerId());
            info.setHostelName(updatedInfo.getHostelName());
            info.setHostelType(updatedInfo.getHostelType());
            info.setHostelAdress(updatedInfo.getHostelAdress());
            info.setLocation(updatedInfo.getLocation());
            info.setCity(updatedInfo.getCity());
            info.setIsDeleted(updatedInfo.getIsDeleted());
            return repository.save(info);
        }).orElseThrow(() -> new RuntimeException("HostelOwnerInfo not found with id: " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
