package com.bliss.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelUser;

@Repository
public interface HostelUserRepository extends JpaRepository<HostelUser, Long> {
    List<HostelUser> findByHostelId(int hostelId);
    List<HostelUser> findByHostelIdAndIsVacatedFalseAndIsApprovedTrue(int hostelId);
    List<HostelUser> findByHostelIdAndIsVacatedTrueAndIsApprovedTrue(int hostelId);
    List<HostelUser> findByHostelIdAndIsApprovedFalseAndIsVacatedFalse(int hostelId);
    Optional<HostelUser> findByEmail(String email);
    Optional<HostelUser> findByUsernameAndPassword(String username, String password);
    
    @Query("SELECT u FROM HostelUser u WHERE LOWER(u.username) = LOWER(:username) AND LOWER(u.email) = LOWER(:email)")
    Optional<HostelUser> findByUsernameAndEmailIgnoreCase(@Param("username") String username, @Param("email") String email);
	Optional<HostelUser> findByUsernameAndEmail(String username, String email);
	Optional<HostelUser> findByHostelId(Long hostelId);


}