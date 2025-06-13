
package com.bliss.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.Application;

import jakarta.transaction.Transactional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>{
    List<Application> findByVacatedFromHostel(String vacatedFromHostel);
    Application findByUsernameAndPassword(String username, String password);
	Application findByUsername(String username);
	 Application findByUsernameAndEmail(String username, String email);
	 boolean existsByUsername(String username);
	 List<Application> findAllByOrderByIdAsc();
//	 List<Application> findByHostelname(String hostelname);
	 List<Application> findByHostelnameAndVacatedFromHostel(String hostelname, String vacatedFromHostel);
	 
	// Method to find applications by 'did' field
	    List<Application> findByDid(String did);

	    // Alternatively, you can use a custom query
	    @Query("SELECT a FROM Application a WHERE a.did = :did")
	    List<Application> findApplicationsByDid(String did);

	    @Transactional
	    @Modifying
	    @Query("UPDATE Application a SET a.password = ?1 WHERE a.did = ?2")
	    int updatePasswordByDid(String password, String did);
	    
	    List<Application> findByRole(String role);
	    
	    
	    List<Application> findByDidIsNotNull();

	    List<Application> findByHostelnameAndVacatedFromHostelOrderByIdAsc(String hostelname, String vacatedFromHostel);
	    
	    List<Application> findByHostelnameOrderByIdAsc(String hostelname);
	    
 
	    
	    @Query("SELECT a FROM Application a WHERE a.hostelname = :hostelname")
	    List<Application> findByHostelname(String hostelname);
	    
	    
}