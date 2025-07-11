package com.bliss.www.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelImages;
import com.bliss.www.repository.HostelImagesRepository;

@Service
public class HostelImagesService {

    @Autowired
    private HostelImagesRepository repository;

    // Save multiple images after converting each MultipartFile to base64 string
    public void saveImages(List<MultipartFile> images, Integer hostelId) {
        List<HostelImages> hostelImages = images.stream().map(file -> {
            try {
                String base64Image = java.util.Base64.getEncoder().encodeToString(file.getBytes());
                return new HostelImages(hostelId, base64Image);
            } catch (IOException e) {
                throw new RuntimeException("Failed to convert image to base64", e);
            }
        }).collect(Collectors.toList());

        repository.saveAll(hostelImages);
    }

    public List<HostelImages> getAllImages() {
        return repository.findAll();
    }

    public Optional<HostelImages> getImageById(Long id) {
        return repository.findById(id);
    }

    public List<HostelImages> getImagesByHostelId(Integer hostelId) {
        return repository.findByHostelid(hostelId);
    }

    public Optional<HostelImages> updateImage(Long id, HostelImages updatedImage) {
        return repository.findById(id).map(existing -> {
            existing.setHostelid(updatedImage.getHostelid());
            existing.setImage(updatedImage.getImage());
            return repository.save(existing);
        });
    }

    public boolean deleteImage(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
