package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Otp;
import com.bliss.www.model.HostelOwner;
import com.bliss.www.repository.OtpRepository;
import com.bliss.www.repository.HostelOwnerRepository;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private HostelOwnerRepository hostelOwnerRepository;

    @Autowired
    private JavaMailSender mailSender;

    private String generateOtp() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }

    public String generateAndSendOtp(String email) {
        // Step 1: Check if email already registered
        Optional<HostelOwner> existingUser = hostelOwnerRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            // Email already exists, return warning
            return "Email already exists. Please use a different email.";
        }

        // Step 2: Generate OTP
        String otpCode = generateOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

        // Step 3: Save OTP
        Otp otp = otpRepository.findByEmail(email).orElse(new Otp());
        otp.setEmail(email);
        otp.setCode(otpCode);
        otp.setExpiryTime(expiryTime);
        otpRepository.save(otp);

        // Step 4: Send OTP via email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otpCode + ". It will expire in 5 minutes.");
        mailSender.send(message);

        return "OTP sent successfully";
    }

    public boolean verifyOtp(String email, String code) {
        return otpRepository.findByEmailAndCode(email, code)
                .filter(otp -> otp.getExpiryTime().isAfter(LocalDateTime.now()))
                .isPresent();
    }
}
