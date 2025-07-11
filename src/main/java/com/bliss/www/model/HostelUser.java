package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hostel_user_table")
public class HostelUser {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hostel_user_seq")
    @SequenceGenerator(name = "hostel_user_seq", sequenceName = "hostel_user_sequence", allocationSize = 1)
    private Long id;

    private int hostelId;
    private String dateOfJoining;
    private String roomNumber;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private Integer age;
    private String aadhaarNumber;
    private String address;
    private String candidateMobileNumber;
    private String parentMobileNumber;
    private String purposeOfJoining;
    private Boolean vehicle;
    private String vehicleNumber;
    private Boolean termsConditions;
    private String nextFeeDate;
    private String paymentCompleted;
    private String feeAmount;
    private String vacatedFromHostel = "false";
    private String role;
    private String username;
    private String email;
    private String password;
    private String hostelname;
    private String createdDate;
    private String did;
    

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
