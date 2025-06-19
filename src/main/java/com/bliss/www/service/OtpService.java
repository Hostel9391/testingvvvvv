package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Otp;
import com.bliss.www.repository.OtpRepository;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private JavaMailSender mailSender;

    // Generate 6-digit OTP
    private String generateOtp() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000); // ensures 6 digits
        return String.valueOf(number);
    }

    public void generateAndSendOtp(String email) {
        String otpCode = generateOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

        // Update or create OTP
        Otp otp = otpRepository.findByEmail(email).orElse(new Otp());
        otp.setEmail(email);
        otp.setCode(otpCode);
        otp.setExpiryTime(expiryTime);

        otpRepository.save(otp);

        // Send email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otpCode + ". It will expire in 5 minutes.");
        mailSender.send(message);
    }

    public boolean verifyOtp(String email, String code) {
        return otpRepository.findByEmailAndCode(email, code)
                .filter(otp -> otp.getExpiryTime().isAfter(LocalDateTime.now()))
                .isPresent();
    }
}
