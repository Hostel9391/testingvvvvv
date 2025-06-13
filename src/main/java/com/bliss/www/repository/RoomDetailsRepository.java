package com.bliss.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.RoomDetails;

@Repository
public interface RoomDetailsRepository extends JpaRepository<RoomDetails, Integer> {

}