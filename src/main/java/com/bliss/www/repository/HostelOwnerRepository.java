package com.bliss.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bliss.www.dto.HostelOwnerDetailsDTO;
import com.bliss.www.model.HostelOwner;

@Repository
public interface HostelOwnerRepository extends JpaRepository<HostelOwner, Long> {

    boolean existsByUsername(String username);

    Optional<HostelOwner> findByUsernameAndPasswordAndIsDeletedFalse(String username, String password);

    Optional<HostelOwner> findByEmail(String email);

	void deleteById(Integer id);

	Optional<HostelOwner> findByUsernameAndEmail(String username, String email);

	Optional<HostelOwner> findById(Integer ownerId);
	
	@Query("SELECT new com.bliss.www.dto.HostelOwnerDetailsDTO(ho.id, ho.firstName, ho.lastName, ho.phoneNumber, ho.email, ho.permanentAddress, ho.username, ho.role) " +
	           "FROM AddNewHostels anh JOIN HostelOwner ho ON anh.ownerId = ho.id " +
	           "WHERE anh.id = :hostelId")
	    List<HostelOwnerDetailsDTO> findHostelOwnerDetailsByHostelId(Long hostelId);
	
	 
	
	@Query("SELECT ho FROM HostelOwner ho WHERE ho.id = " +
	           "(SELECT ah.ownerId FROM AddNewHostels ah WHERE ah.id = :hostelId)")
	    HostelOwner findOwnerByHostelId(@Param("hostelId") Long hostelId);
}
