package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Review;
import com.bliss.www.repository.ReviewRepository;

@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;

    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAllByOrderByIdDesc();
    }

    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    public Review updateReview(Long id, Review reviewDetails) {
        Review review = reviewRepository.findById(id).orElseThrow();
        review.setName(reviewDetails.getName());
        review.setReviews(reviewDetails.getReviews());
        review.setRating(reviewDetails.getRating());
        review.setHostelName(reviewDetails.getHostelName());
        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

//    public List<Review> getReviewsByHostelName(String hostelName) {
//        return reviewRepository.findByHostelName(hostelName);
//    }
    
    public List<Review> getReviewsByHostelName(String hostelName) {
        return reviewRepository.findByHostelNameOrderByIdDesc(hostelName);
    }

	 
}