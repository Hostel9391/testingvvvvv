package com.bliss.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.AddNewHostels;

import jakarta.transaction.Transactional;

@Repository
public interface AddNewHostelsRepository extends JpaRepository<AddNewHostels, Long> {
    List<AddNewHostels> findByOwnerId(int ownerId);

    @Modifying
    @Transactional
    @Query("UPDATE AddNewHostels h SET h.googleMapAddress = :googleMapAddress WHERE h.id = :id")
    int updateGoogleMapAddressById(Long id, String googleMapAddress);
    
    Optional<AddNewHostels> findById(Long id);
}
