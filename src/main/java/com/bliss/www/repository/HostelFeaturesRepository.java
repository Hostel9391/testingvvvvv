package com.bliss.www.repository;

import java.util.List;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bliss.www.model.HostelFeatures;

@SpringBootApplication(scanBasePackages = "com.example")
public interface HostelFeaturesRepository extends JpaRepository<HostelFeatures, Long> {
    List<HostelFeatures> findByHostelId(int hostelId);
}
