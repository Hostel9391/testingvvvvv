package com.bliss.www.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.service.HostelUserOtpService;

@CrossOrigin(origins = "https://hostelmobileuserapp.netlify.app/")
@RestController
@RequestMapping("/api/hosteluserotp")
public class HostelUserOtpController {

    @Autowired
    private HostelUserOtpService hostelUserOtpService;

    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestParam String email) {
        String result = hostelUserOtpService.generateAndSendOtp(email);
        if ("OTP sent successfully".equals(result)) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(400).body(result);
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestParam String email, @RequestParam String code) {
        boolean isValid = hostelUserOtpService.verifyOtp(email, code);
        if (isValid) {
            return ResponseEntity.ok("OTP verified successfully");
        } else {
            return ResponseEntity.status(400).body("Invalid or expired OTP");
        }
    }
}
