package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.Holiday;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Integer> {
    List<Holiday> findByHostelId(Integer hostelId);
    List<Holiday> findByOwnerId(Integer ownerId);
}
