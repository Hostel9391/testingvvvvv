package com.bliss.www.service;

import com.bliss.www.model.AadhaarFile;
import com.bliss.www.repository.AadhaarFileRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

@Service
public class AadhaarService {

    private final AadhaarFileRepository repository;

    @Value("${app.secret.key}")
    private String secretKey;

    public AadhaarService(AadhaarFileRepository repository) {
        this.repository = repository;
    }

    private byte[] encrypt(byte[] input, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "AES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv));
        return cipher.doFinal(input);
    }

    private byte[] decrypt(byte[] encrypted, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "AES");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv));
        return cipher.doFinal(encrypted);
    }

    @Transactional
    public void saveEncryptedFiles(MultipartFile front, MultipartFile back, String userId) throws Exception {
        byte[] frontIv = new byte[16];
        byte[] backIv = new byte[16];
        new SecureRandom().nextBytes(frontIv);
        new SecureRandom().nextBytes(backIv);

        byte[] encryptedFront = encrypt(front.getBytes(), frontIv);
        byte[] encryptedBack = encrypt(back.getBytes(), backIv);

        AadhaarFile entity = new AadhaarFile();
        entity.setUserId(userId);
        entity.setFrontImage(encryptedFront);
        entity.setBackImage(encryptedBack);
        entity.setFrontIv(frontIv);
        entity.setBackIv(backIv);

        repository.save(entity);
    }

    @Transactional
    public byte[] getDecryptedFrontImage(String userId) throws Exception {
        AadhaarFile file = repository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return decrypt(file.getFrontImage(), file.getFrontIv());
    }

    @Transactional
    public byte[] getDecryptedBackImage(String userId) throws Exception {
        AadhaarFile file = repository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return decrypt(file.getBackImage(), file.getBackIv());
    }
}
