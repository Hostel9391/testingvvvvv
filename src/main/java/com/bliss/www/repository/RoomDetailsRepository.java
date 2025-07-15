package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.RoomDetails;

@Repository
public interface RoomDetailsRepository extends JpaRepository<RoomDetails, Integer> {

	List<RoomDetails> findByHostelId(Integer hostelId);
}