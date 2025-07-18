package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.RoomDetails;

@Repository
public interface RoomDetailsRepository extends JpaRepository<RoomDetails, Integer> {

	List<RoomDetails> findByHostelId(Integer hostelId);
	
	@Query("SELECT r.roomNo FROM RoomDetails r WHERE r.hostelId = :hostelId AND r.isDeleted = false")
    List<String> findRoomNosByHostelId(@Param("hostelId") Integer hostelId);
}