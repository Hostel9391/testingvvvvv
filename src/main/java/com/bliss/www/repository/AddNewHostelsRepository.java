package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.AddNewHostels;

@Repository
public interface AddNewHostelsRepository extends JpaRepository<AddNewHostels, Long> {
    List<AddNewHostels> findByOwnerId(int ownerId);
}
