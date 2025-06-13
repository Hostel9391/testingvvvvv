package com.bliss.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelOwner;

@Repository
public interface HostelOwnerRepository extends JpaRepository<HostelOwner, Integer> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
