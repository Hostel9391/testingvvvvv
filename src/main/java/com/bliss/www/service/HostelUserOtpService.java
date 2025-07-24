package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bliss.www.model.HostelUser;
import com.bliss.www.model.HostelUserOtp;
import com.bliss.www.repository.HostelUserOtpRepository;
import com.bliss.www.repository.HostelUserRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class HostelUserOtpService {

    @Autowired
    private HostelUserOtpRepository hostelUserOtpRepository;

    @Autowired
    private HostelUserRepository hostelUserRepository;

    @Autowired
    private JavaMailSender mailSender;

    private String generateOtpCode() {
        return String.format("%06d", new Random().nextInt(1_000_000));
    }

    @Transactional
    public String sendOtpToEmail(String rawEmail) throws MessagingException {
        String email = rawEmail.trim().toLowerCase();
        System.out.println("Sending OTP to: " + email);

        // 1. Check if email is already registered
        Optional<HostelUser> existingUserOpt = hostelUserRepository.findByEmail(email);
        if (existingUserOpt.isPresent()) {
            return "Warning: Email already registered.";
        }

        // 2. Check if OTP already exists and is not expired
        Optional<HostelUserOtp> existingOtpOpt = hostelUserOtpRepository.findByEmail(email);
        if (existingOtpOpt.isPresent()) {
            HostelUserOtp existingOtp = existingOtpOpt.get();
            if (existingOtp.getExpiryTime().isAfter(LocalDateTime.now())) {
                return "Warning: OTP already sent. Please wait before requesting again.";
            }
        }

        // 3. Generate new OTP
        String otpCode = generateOtpCode();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(10);
        System.out.println("Generated OTP: " + otpCode + ", Expires at: " + expiryTime);

        // 4. Save new or update existing OTP record
        HostelUserOtp otp = existingOtpOpt.orElse(new HostelUserOtp());
        otp.setEmail(email);
        otp.setCode(otpCode);
        otp.setExpiryTime(expiryTime);
        hostelUserOtpRepository.save(otp);

        // 5. Send email
        sendEmail(email, otpCode);

        return "OTP sent successfully.";
    }

    private void sendEmail(String to, String otpCode) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, false);
        helper.setTo(to);
        helper.setSubject("Your OTP Code");
        helper.setText("Your OTP code is: " + otpCode);
        mailSender.send(message);
    }

    public boolean verifyOtp(String email, String code) {
        return hostelUserOtpRepository.findByEmailAndCode(email, code)
                .filter(otp -> otp.getExpiryTime().isAfter(LocalDateTime.now()))
                .isPresent();
    }
}
