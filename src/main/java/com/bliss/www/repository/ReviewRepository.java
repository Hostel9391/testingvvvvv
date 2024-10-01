package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByHostelName(String hostelName);
    
    List<Review> findAllByOrderByIdDesc();
    
    List<Review> findByHostelNameOrderByIdDesc(String hostelName);
    
}