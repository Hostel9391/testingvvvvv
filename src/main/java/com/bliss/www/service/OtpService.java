package com.bliss.www.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.model.Otp;
import com.bliss.www.repository.HostelOwnerRepository;
import com.bliss.www.repository.OtpRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private HostelOwnerRepository hostelOwnerRepository;

    @Autowired
    private JavaMailSender mailSender;

    private String generateOtpCode() {
        return String.format("%06d", new Random().nextInt(1_000_000));
    }

//    @Transactional
//    public String sendOtpToEmail(String rawEmail) throws MessagingException {
//        String email = rawEmail.trim().toLowerCase();
//
//        Optional<HostelOwner> existingOwnerOpt = hostelOwnerRepository.findByEmail(email);
//
//        if (existingOwnerOpt.isPresent()) {
//            HostelOwner owner = existingOwnerOpt.get();
//            if (!Boolean.TRUE.equals(owner.getIsDeleted())) {
//                return "Email already exists.";
//            } else {
//                hostelOwnerRepository.deleteById(owner.getId());
//                System.out.println("Deleted logically removed owner: " + email);
//            }
//        }
//
//        String otpCode = generateOtpCode();
//        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(10);
//
//        otpRepository.findByEmail(email).ifPresent(otpRepository::delete);
//
//        Otp otp = new Otp(email, otpCode, expiryTime);
//        otpRepository.save(otp);
//
//        sendEmail(email, otpCode);
//        System.out.println("OTP sent to email: " + email);
//
//        return "OTP sent successfully.";
//    }
//
//    private void sendEmail(String to, String otpCode) throws MessagingException {
//        MimeMessage message = mailSender.createMimeMessage();
//        MimeMessageHelper helper = new MimeMessageHelper(message, false);
//        helper.setTo(to);
//        helper.setSubject("Your OTP Code");
//        helper.setText("Your OTP code is: " + otpCode);
//        mailSender.send(message);
//    }
    
    
    @Transactional
    public String sendOtpToEmail(String rawEmail) throws MessagingException {
        String email = rawEmail.trim().toLowerCase();

        Optional<HostelOwner> existingOwnerOpt = hostelOwnerRepository.findByEmail(email);

        if (existingOwnerOpt.isPresent()) {
            HostelOwner owner = existingOwnerOpt.get();
            if (!Boolean.TRUE.equals(owner.getIsDeleted())) {
                return "Email already exists.";
            } else {
                hostelOwnerRepository.deleteById(owner.getId());
                System.out.println("Deleted logically removed owner: " + email);
            }
        }

        String otpCode = generateOtpCode();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(10);

        // Changed logic here: update if present, else save new
        Optional<Otp> existingOtpOpt = otpRepository.findByEmail(email);
        if (existingOtpOpt.isPresent()) {
            Otp existingOtp = existingOtpOpt.get();
            existingOtp.setCode(otpCode);
            existingOtp.setExpiryTime(expiryTime);
            otpRepository.save(existingOtp);
        } else {
            Otp otp = new Otp(email, otpCode, expiryTime);
            otpRepository.save(otp);
        }

        sendEmail(email, otpCode);
        System.out.println("OTP sent to email: " + email);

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

	public String verifyOtp(String rawEmail, String code) {
        String email = rawEmail.trim().toLowerCase();
        Optional<Otp> otpOpt = otpRepository.findByEmailAndCode(email, code);

        if (otpOpt.isEmpty()) {
            return "Invalid OTP";
        }

        Otp otp = otpOpt.get();

        if (otp.getExpiryTime().isBefore(LocalDateTime.now())) {
            return "OTP expired";
        }

        return "OTP verified successfully";
    }
}
