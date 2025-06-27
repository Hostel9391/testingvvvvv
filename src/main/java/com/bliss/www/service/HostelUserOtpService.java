package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelUserOtp;
import com.bliss.www.repository.HostelUserOtpRepository;
import com.bliss.www.repository.HostelUserRepository;

@Service
public class HostelUserOtpService {

    @Autowired
    private HostelUserOtpRepository hostelUserOtpRepository;
    
    @Autowired
    private HostelUserRepository hostelUserRepository;


    @Autowired
    private JavaMailSender mailSender;

    private String generateOtp() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }

    public String generateAndSendOtp(String email) {
        // Check if email already exists in hostel_user_table
        boolean emailExists = hostelUserRepository.findAll()
                                   .stream()
                                   .anyMatch(user -> email.equalsIgnoreCase(user.getEmail()));

        if (emailExists) {
            return "This email is already registered";
        }

        String otpCode = generateOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

        HostelUserOtp otp = hostelUserOtpRepository.findByEmail(email).orElse(new HostelUserOtp());
        otp.setEmail(email);
        otp.setCode(otpCode);
        otp.setExpiryTime(expiryTime);
        hostelUserOtpRepository.save(otp);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your Hostel User OTP Code");
        message.setText("Your OTP is: " + otpCode + ". It will expire in 5 minutes.");
        mailSender.send(message);

        return "OTP sent successfully";
    }


    public boolean verifyOtp(String email, String code) {
        return hostelUserOtpRepository.findByEmailAndCode(email, code)
                .filter(otp -> otp.getExpiryTime().isAfter(LocalDateTime.now()))
                .isPresent();
    }
}
