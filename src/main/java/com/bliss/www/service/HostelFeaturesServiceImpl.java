package com.bliss.www.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelFeatures;
import com.bliss.www.repository.HostelFeaturesRepository;

@Service
public class HostelFeaturesServiceImpl implements HostelFeaturesService {

    private final HostelFeaturesRepository repository;

    public HostelFeaturesServiceImpl(HostelFeaturesRepository repository) {
        this.repository = repository;
    }

    @Override
    public HostelFeatures create(HostelFeatures features) {
        return repository.save(features);
    }

    @Override
    public List<HostelFeatures> getAll() {
        System.out.println("Service: fetching all features");
        return repository.findAll();
    }
    @Override
    public HostelFeatures getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<HostelFeatures> getByHostelId(int hostelId) {
        return repository.findByHostelId(hostelId);
    }

    @Override
    public HostelFeatures update(Long id, HostelFeatures features) {
        HostelFeatures existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setFacilities(features.getFacilities());
            existing.setHostelId(features.getHostelId());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
