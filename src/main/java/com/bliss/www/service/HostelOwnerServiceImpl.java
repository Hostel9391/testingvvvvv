package com.bliss.www.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.HostelOwner;

public interface HostelOwnerServiceImpl {

	HostelOwner uploadImages(Integer id, MultipartFile profileImage,
            MultipartFile aadharFrontImage,
            MultipartFile aadharBackImage) throws IOException;

byte[] getProfileImage(Integer id);
byte[] getAadharFrontImage(Integer id);
byte[] getAadharBackImage(Integer id);
}
