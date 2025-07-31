package com.bliss.www.dto;

import org.springframework.web.multipart.MultipartFile;

public class HostelUserDTO {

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
    private Boolean isVacated;
    private Boolean isApproved;

    private MultipartFile profileImage;
    private MultipartFile aadhaarFront;
    private MultipartFile aadhaarBack;

    // Getters and setters for all fields

    public int getHostelId() { return hostelId; }
    public void setHostelId(int hostelId) { this.hostelId = hostelId; }

    public String getDateOfJoining() { return dateOfJoining; }
    public void setDateOfJoining(String dateOfJoining) { this.dateOfJoining = dateOfJoining; }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getAadhaarNumber() { return aadhaarNumber; }
    public void setAadhaarNumber(String aadhaarNumber) { this.aadhaarNumber = aadhaarNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCandidateMobileNumber() { return candidateMobileNumber; }
    public void setCandidateMobileNumber(String candidateMobileNumber) { this.candidateMobileNumber = candidateMobileNumber; }

    public String getParentMobileNumber() { return parentMobileNumber; }
    public void setParentMobileNumber(String parentMobileNumber) { this.parentMobileNumber = parentMobileNumber; }

    public String getPurposeOfJoining() { return purposeOfJoining; }
    public void setPurposeOfJoining(String purposeOfJoining) { this.purposeOfJoining = purposeOfJoining; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getNextFeeDate() { return nextFeeDate; }
    public void setNextFeeDate(String nextFeeDate) { this.nextFeeDate = nextFeeDate; }

    public String getPaymentCompleted() { return paymentCompleted; }
    public void setPaymentCompleted(String paymentCompleted) { this.paymentCompleted = paymentCompleted; }

    public String getFeeAmount() { return feeAmount; }
    public void setFeeAmount(String feeAmount) { this.feeAmount = feeAmount; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getHostelname() { return hostelname; }
    public void setHostelname(String hostelname) { this.hostelname = hostelname; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public Boolean getVehicle() { return vehicle; }
    public void setVehicle(Boolean vehicle) { this.vehicle = vehicle; }

    public Boolean getTermsConditions() { return termsConditions; }
    public void setTermsConditions(Boolean termsConditions) { this.termsConditions = termsConditions; }

    public Boolean getIsVacated() { return isVacated; }
    public void setIsVacated(Boolean isVacated) { this.isVacated = isVacated; }

    public Boolean getIsApproved() { return isApproved; }
    public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; }

    public MultipartFile getProfileImage() { return profileImage; }
    public void setProfileImage(MultipartFile profileImage) { this.profileImage = profileImage; }

    public MultipartFile getAadhaarFront() { return aadhaarFront; }
    public void setAadhaarFront(MultipartFile aadhaarFront) { this.aadhaarFront = aadhaarFront; }

    public MultipartFile getAadhaarBack() { return aadhaarBack; }
    public void setAadhaarBack(MultipartFile aadhaarBack) { this.aadhaarBack = aadhaarBack; }
}
