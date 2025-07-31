package com.bliss.www.model;

import org.springframework.web.multipart.MultipartFile;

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
    private int roomNumber;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private Integer age;
    private String aadhaarNumber;
    private String address;
    private String candidateMobileNumber;
    private String parentMobileNumber;
    private String purposeOfJoining;
    private String vehicleNumber;
    private String nextFeeDate;
    private String paymentCompleted;
    private String feeAmount;
    private String email;
    private String username;
    private String password;
    private String hostelname;
    private String createdDate;
    private Boolean vehicle;
    private Boolean termsConditions;
    private boolean isVacated = false;
    private Boolean isApproved = false;
    
    @Lob
    @Column(name = "profile_image")
    private byte[] profileImage;
    
    private String aadhaarFrontEncryptedFileName;
    private String aadhaarBackEncryptedFileName;

    public Boolean getIsVacated() {
        return isVacated;
    }

    public void setIsVacated(Boolean isVacated) {
        this.isVacated = isVacated;
    }

    public Boolean getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(Boolean isApproved) {
        this.isApproved = isApproved;
    }

	 

     

    
}