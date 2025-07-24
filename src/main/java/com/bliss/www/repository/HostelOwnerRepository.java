package com.bliss.www.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelOwner;

@Repository
public interface HostelOwnerRepository extends JpaRepository<HostelOwner, Long> {

    boolean existsByUsername(String username);

    Optional<HostelOwner> findByUsernameAndPasswordAndIsDeletedFalse(String username, String password);

    Optional<HostelOwner> findByEmail(String email);

	void deleteById(Integer id);

	Optional<HostelOwner> findByUsernameAndEmail(String username, String email);

	Optional<HostelOwner> findById(Integer ownerId);
}
