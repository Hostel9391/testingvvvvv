package com.bliss.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelOwnerInfo;

@Repository
public interface HostelOwnerInfoRepository extends JpaRepository<HostelOwnerInfo, Integer> {
	
}

