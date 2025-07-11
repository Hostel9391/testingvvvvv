package com.bliss.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelImages;

@Repository
public interface HostelImagesRepository extends JpaRepository<HostelImages, Long> {
    List<HostelImages> findByHostelid(Integer hostelid);
}
