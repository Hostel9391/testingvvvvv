package com.bliss.www.repository;
 

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bliss.www.model.AadhaarFile;

public interface AadhaarFileRepository extends JpaRepository<AadhaarFile, Long> {
    Optional<AadhaarFile> findByUserId(String userId);
}
