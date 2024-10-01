package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bliss.www.model.Hostel;

public interface HostelRepository extends JpaRepository<Hostel, Long> {


	List<Hostel> findByUserId(Long userId);

	List<Hostel> findByHostelName(String hostelName);
}