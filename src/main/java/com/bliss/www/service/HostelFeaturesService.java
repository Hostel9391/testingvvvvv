package com.bliss.www.service;

import java.util.List;

import com.bliss.www.model.HostelFeatures;

public interface HostelFeaturesService {
    HostelFeatures create(HostelFeatures features);
    List<HostelFeatures> getAll();
    HostelFeatures getById(Long id);
    List<HostelFeatures> getByHostelId(int hostelId);
    HostelFeatures update(Long id, HostelFeatures features);
    void delete(Long id);
}
