package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bliss.www.model.HostelOwnerInfo;

public interface HostelOwnerInfoRepository extends JpaRepository<HostelOwnerInfo, Integer> {
    List<HostelOwnerInfo> findByHostelOwnerId(Integer hostelOwnerId);
}
