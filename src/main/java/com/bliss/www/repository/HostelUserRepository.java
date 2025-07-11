package com.bliss.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelUser;

@Repository
public interface HostelUserRepository extends JpaRepository<HostelUser, Long> {

	Optional<HostelUser> findByUsernameAndPassword(String username, String password);
	List<HostelUser> findByHostelId(int hostelId);
	 
}
