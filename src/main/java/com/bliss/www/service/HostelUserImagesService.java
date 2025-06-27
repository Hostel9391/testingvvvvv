package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelUserImages;
import com.bliss.www.repository.HostelUserImagesRepository;

@Service
public class HostelUserImagesService {

    @Autowired
    private HostelUserImagesRepository hostelUserImagesRepository;

    public HostelUserImages saveOrUpdateHostelUserImages(Long id, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
        HostelUserImages images;
        if (id != null) {
            Optional<HostelUserImages> existing = hostelUserImagesRepository.findById(id);
            images = existing.orElse(new HostelUserImages());
        } else {
            images = new HostelUserImages();
        }

        if (file1 != null && !file1.isEmpty()) {
            images.setData1(file1.getBytes());
            images.setContentType1(file1.getContentType());
            images.setName1(file1.getOriginalFilename());
        }
        if (file2 != null && !file2.isEmpty()) {
            images.setData2(file2.getBytes());
            images.setContentType2(file2.getContentType());
            images.setName2(file2.getOriginalFilename());
        }
        if (file3 != null && !file3.isEmpty()) {
            images.setData3(file3.getBytes());
            images.setContentType3(file3.getContentType());
            images.setName3(file3.getOriginalFilename());
        }

        return hostelUserImagesRepository.save(images);
    }

    public List<HostelUserImages> getAllHostelUserImages() {
        return hostelUserImagesRepository.findAll();
    }

    public Optional<HostelUserImages> getHostelUserImagesById(Long id) {
        return hostelUserImagesRepository.findById(id);
    }

    public boolean deleteHostelUserImages(Long id) {
        if (hostelUserImagesRepository.existsById(id)) {
            hostelUserImagesRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
