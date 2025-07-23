package com.bliss.www.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.service.OtpService;

import jakarta.mail.MessagingException;

@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
@RestController
@RequestMapping("/api/otp")
public class OtpController {

    @Autowired
    private OtpService otpService;

    @PostMapping("/send")
    public ResponseEntity<?> sendOtp(@RequestParam String email) {
        try {
            String result = otpService.sendOtpToEmail(email);
            if (result.equals("Email already exists.")) {
                return ResponseEntity.badRequest().body(result);
            }
            return ResponseEntity.ok(result);
        } catch (MessagingException e) {
            return ResponseEntity.status(500).body("Failed to send OTP.");
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestParam String email, @RequestParam String code) {
        String result = otpService.verifyOtp(email, code);

        switch (result) {
            case "OTP verified successfully":
                return ResponseEntity.ok(result);
            case "OTP expired":
                return ResponseEntity.badRequest().body(result);
            case "Invalid OTP":
            default:
                return ResponseEntity.badRequest().body("Invalid or expired OTP");
        }
    }
}
