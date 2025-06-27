  package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.model.Otp;
import com.bliss.www.repository.HostelOwnerRepository;
import com.bliss.www.repository.OtpRepository;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private HostelOwnerRepository hostelOwnerRepository;

    @Autowired
    private JavaMailSender mailSender;

    // Generate 6-digit OTP
    private String generateOtp() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000); // ensures 6 digits
        return String.valueOf(number);
    }

    public String generateAndSendOtp(String email) {
        // ✅ Check if email already exists
        Optional<HostelOwner> existingOwner = hostelOwnerRepository.findByEmail(email);
        if (existingOwner.isPresent()) {
            return "Email already registered.";
        }

        // Proceed with OTP generation
        String otpCode = generateOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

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

        return "OTP sent successfully.";
    }

//    public String verifyOtp(String email, String code) {
//        // ✅ First, check if email already exists in hostel owner table
//        if (hostelOwnerRepository.findByEmail(email).isPresent()) {
//            return "Email already registered.";
//        }
    public boolean verifyOtp(String email, String code) {
        return otpRepository.findByEmailAndCode(email, code)
                .filter(otp -> otp.getExpiryTime().isAfter(LocalDateTime.now()))
                .isPresent();
    }

	 
}
