
package com.bliss.www.service;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.Application;
import com.bliss.www.model.Image;
import com.bliss.www.repository.ApplicationRepository;
import com.bliss.www.repository.ImageRepository;

@Service
public class ImageService {

    @Autowired
    private ImageRepository imageRepository;
    
    @Autowired
    private ApplicationRepository applicationRepository;

    // Save images for an existing image entity or create a new one
//    public Image saveImages(Long id, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
//        Image image;
//        if (id != null) {
//            Optional<Image> existingImage = imageRepository.findById(id);
//            if (existingImage.isPresent()) {
//                image = existingImage.get();
//            } else {
//                throw new IllegalArgumentException("Image with id " + id + " does not exist");
//            }
//        } else {
//            image = new Image();
//        }
//
//        if (file1 != null) {
//            image.setData1(file1.getBytes());
//            image.setContentType1(file1.getContentType());
//            image.setName1(file1.getOriginalFilename());
//        }
//
//        if (file2 != null) {
//            image.setData2(file2.getBytes());
//            image.setContentType2(file2.getContentType());
//            image.setName2(file2.getOriginalFilename());
//        }
//
//        if (file3 != null) {
//            image.setData3(file3.getBytes());
//            image.setContentType3(file3.getContentType());
//            image.setName3(file3.getOriginalFilename());
//        }
//
//        return imageRepository.save(image);
//    }

    public Optional<Image> getImage(Long id) {
        return imageRepository.findById(id);
    }
    public boolean deleteImage(Long id) {
        // Check if the image exists
        if (imageRepository.existsById(id)) {
            try {
                // Delete the image
                imageRepository.deleteById(id);
                return true;
            } catch (Exception e) {
                // Log the exception if needed
                return false;
            }
        }
        return false; // Image not found
    }

//	public  Image addName(Image image) {
//		// TODO Auto-generated method stub
//		return imageRepository.save(image);
//	}
//	
//	  public Image saveImages(Long applicationId, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
//	        // Fetch the Application object by its ID
//	        Application application = ApplicationRepository.findById(Id)
//	                .orElseThrow(() -> new RuntimeException("Application not found with id " + applicationId));
//
//	        // Create new Image object
//	        Image image = new Image();
//	        image.setApplication(application);  // Link the image with the application
//
//	        // Set the image data for file1, file2, file3
//	        image.setData1(file1.getBytes());
//	        image.setName1(file1.getOriginalFilename());
//	        image.setContentType1(file1.getContentType());
//
//	        image.setData2(file2.getBytes());
//	        image.setName2(file2.getOriginalFilename());
//	        image.setContentType2(file2.getContentType());
//
//	        image.setData3(file3.getBytes());
//	        image.setName3(file3.getOriginalFilename());
//	        image.setContentType3(file3.getContentType());
//
//	        // Save the image to the database
//	        return imageRepository.save(image);
//	    }
    
    public Image saveImages(Long applicationId, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
        // Fetch the Application entity by its ID
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + applicationId));

        // Create a new Image entity
        Image image = new Image();
        image.setApplication(application);  // Link the image to the application

        // Set the image data for file1, file2, file3
        image.setData1(file1.getBytes());
        image.setName1(file1.getOriginalFilename());
        image.setContentType1(file1.getContentType());

        image.setData2(file2.getBytes());
        image.setName2(file2.getOriginalFilename());
        image.setContentType2(file2.getContentType());

        image.setData3(file3.getBytes());
        image.setName3(file3.getOriginalFilename());
        image.setContentType3(file3.getContentType());

        // Save the Image entity to the database
        return imageRepository.save(image);
    }
}