package com.bliss.www.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.bliss.www.model.HostelOwner;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOwnerDetailsWithImages(HostelOwner owner) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(message, true); // true = multipart

        helper.setTo("sathishreddy8639@gmail.com");
        helper.setSubject("Dear Admin,\r\n"
        		+ "\r\n"
        		+ "A new hostel owner has successfully registered on your platform. Here are the details:");
        
        String text = String.format("""
                New Hostel Owner Registration:
                
                Name: %s %s
                Phone: %s
                Email: %s
                Address: %s
                Username: %s
                Role: %s
                """,
                owner.getFirstName(), owner.getLastName(), owner.getPhoneNumber(),
                owner.getEmail(), owner.getPermanentAddress(),
                owner.getUsername(), owner.getRole()
        );

        helper.setText(text);

        // Attach images if available
        if (owner.getProfileImage() != null) {
            helper.addAttachment("profile.jpg", new ByteArrayResource(owner.getProfileImage()));
        }
        if (owner.getAadharFrontImage() != null) {
            helper.addAttachment("aadhar_front.jpg", new ByteArrayResource(owner.getAadharFrontImage()));
        }
        if (owner.getAadharBackImage() != null) {
            helper.addAttachment("aadhar_back.jpg", new ByteArrayResource(owner.getAadharBackImage()));
        }

        mailSender.send(message);
    }

    public void sendEmail(String email, String subject, String body) {
        System.out.println("Sending email to: " + email);  // Debug log
        System.out.println("Email content:\n" + body);     // Debug log

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("sathishreddy8639@gmail.com");             // ← make sure it's NOT hardcoded
        message.setSubject(subject);
        message.setText(body);
        message.setFrom("sathishreddy8639@gmail.com"); // your verified sender

        mailSender.send(message);
    }
}
