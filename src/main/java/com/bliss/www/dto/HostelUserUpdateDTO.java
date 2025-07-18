package com.bliss.www.dto;

import lombok.Data;

//this dto for update code in vacated
@Data
public class HostelUserUpdateDTO {
    private String firstName;
    private String lastName;
    private String email;
    private Integer roomNumber;
    private String dateOfBirth;
    private String dateOfJoining;
    private Integer age;
    private String aadhaarNumber;
    private String address;
    private String candidateMobileNumber;
    private String parentMobileNumber;
    private String purposeOfJoining;
    private String nextFeeDate;
    private String feeAmount;
    private String paymentCompleted;
    private String vehicleNumber;
}
