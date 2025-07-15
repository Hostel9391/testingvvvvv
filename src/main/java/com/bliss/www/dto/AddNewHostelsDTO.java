package com.bliss.www.dto;

import java.util.Base64;

import com.bliss.www.model.AddNewHostels;

public class AddNewHostelsDTO {
    private Long id;
    private int ownerId;
    private String hostelName;
    private String hostelDescription;
    private String hostelAddress;
    private String location;
    private String city;
    private String hostelType;
    private String googleMapAddress;
    private String hostelProfileImageBase64;

    public AddNewHostelsDTO(AddNewHostels hostel) {
        try {
            this.id = hostel.getId();
            this.ownerId = hostel.getOwnerId();
            this.hostelName = hostel.getHostelName();
            this.hostelDescription = hostel.getHostelDescription();
            this.hostelAddress = hostel.getHostelAddress();
            this.location = hostel.getLocation();
            this.city = hostel.getCity();
            this.hostelType = hostel.getHostelType();
            this.googleMapAddress = hostel.getGoogleMapAddress();


            if (hostel.getHostelProfileImage() != null && hostel.getHostelProfileImage().length > 0) {
                this.hostelProfileImageBase64 = Base64.getEncoder().encodeToString(hostel.getHostelProfileImage());
            } else {
                this.hostelProfileImageBase64 = null;
            }
        } catch (Exception e) {
            e.printStackTrace(); // Log the error so you know what's failing
            this.hostelProfileImageBase64 = null; // fail gracefully
        }
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getHostelName() {
        return hostelName;
    }

    public void setHostelName(String hostelName) {
        this.hostelName = hostelName;
    }

    public String getHostelDescription() {
        return hostelDescription;
    }

    public void setHostelDescription(String hostelDescription) {
        this.hostelDescription = hostelDescription;
    }

    public String getHostelAddress() {
        return hostelAddress;
    }

    public void setHostelAddress(String hostelAddress) {
        this.hostelAddress = hostelAddress;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getHostelType() {
        return hostelType;
    }

    public void setHostelType(String hostelType) {
        this.hostelType = hostelType;
    }
    
    public String getGoogleMapAddress() {
        return googleMapAddress;
    }

    public void setGoogleMapAddress(String googleMapAddress) {
        this.googleMapAddress = googleMapAddress;
    }

    public String getHostelProfileImageBase64() {
        return hostelProfileImageBase64;
    }

    public void setHostelProfileImageBase64(String hostelProfileImageBase64) {
        this.hostelProfileImageBase64 = hostelProfileImageBase64;
    }
}
