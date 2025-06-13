package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "hostel_owner")
@Data
public class HostelOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "permanent_address", columnDefinition = "TEXT")
    private String permanentAddress;

    @Column(name = "username", length = 100, unique = true)
    private String username;

    @Column(name = "password", length = 100)
    private String password;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    // Getters and Setters
    // (Omitted for brevity, you can use Lombok to simplify)
    
    @Lob
    @Column(name = "profile_image")
    private byte[] profileImage;

    @Lob
    @Column(name = "aadhar_front_image")
    private byte[] aadharFrontImage;

    @Lob
    @Column(name = "aadhar_back_image")
    private byte[] aadharBackImage;
}