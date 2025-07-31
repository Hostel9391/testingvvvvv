package com.bliss.www.service;

 

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.bliss.www.model.UploadedImage;
import com.bliss.www.repository.UploadedImageRepository;

import jakarta.annotation.PostConstruct;

@Service
public class ImageService {

    private final UploadedImageRepository uploadedImageRepository;

    private static final String KEY = "1234567890123456"; // 16 chars = 128-bit AES key
    private static final String INIT_VECTOR = "RandomInitVector"; // 16 bytes IV

    private final File encryptedDir = new File("encrypted_files");

    public ImageService(UploadedImageRepository uploadedImageRepository) {
        this.uploadedImageRepository = uploadedImageRepository;
    }

    @PostConstruct
    public void init() {
        if (!encryptedDir.exists()) {
            encryptedDir.mkdirs();
        }
    }

    public UploadedImage encryptAndSave(MultipartFile file) throws Exception {
        // Encrypt file bytes
        byte[] encryptedBytes = encrypt(file.getBytes());

        // Generate encrypted file name
        String encryptedFileName = UUID.randomUUID() + ".enc";
        File encryptedFile = new File(encryptedDir, encryptedFileName);

        // Save encrypted bytes to disk
        try (FileOutputStream fos = new FileOutputStream(encryptedFile)) {
            fos.write(encryptedBytes);
        }

        // Save metadata to DB
        UploadedImage image = new UploadedImage(
                file.getOriginalFilename(),
                encryptedFileName,
                LocalDateTime.now()
        );
        return uploadedImageRepository.save(image);
    }

    private byte[] encrypt(byte[] data) throws Exception {
        IvParameterSpec iv = new IvParameterSpec(INIT_VECTOR.getBytes("UTF-8"));
        SecretKeySpec skeySpec = new SecretKeySpec(KEY.getBytes("UTF-8"), "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);

        return cipher.doFinal(data);
    }

    public UploadedImage getImageById(Long id) throws Exception {
        return uploadedImageRepository.findById(id)
                .orElseThrow(() -> new Exception("Image not found with id: " + id));
    }
    // You can add decrypt method here for later

    public byte[] decryptImage(String encryptedFileName) throws Exception {
        File encryptedFile = new File("encrypted_files/" + encryptedFileName);

        if (!encryptedFile.exists()) {
            throw new Exception("Encrypted file not found: " + encryptedFileName);
        }

        // Read the encrypted file bytes
        byte[] encryptedBytes = Files.readAllBytes(encryptedFile.toPath());

        // Prepare AES decryption with same key and IV as encryption
        IvParameterSpec iv = new IvParameterSpec(INIT_VECTOR.getBytes("UTF-8"));
        SecretKeySpec skeySpec = new SecretKeySpec(KEY.getBytes("UTF-8"), "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);

        // Decrypt and return original bytes
        return cipher.doFinal(encryptedBytes);
    }

}
