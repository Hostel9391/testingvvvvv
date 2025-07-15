package com.bliss.www.dto;

import com.bliss.www.model.HostelUser;
import lombok.Data;

import java.util.Base64;

@Data
public class HostelUserDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private int roomNumber;
    private String candidateMobileNumber;

    private String profileImageBase64;
    private String aadharFrontImageBase64;
    private String aadharBackImageBase64;

    public HostelUserDTO(HostelUser user) {
        this.id = user.getId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.roomNumber = user.getRoomNumber();
        this.candidateMobileNumber = user.getCandidateMobileNumber();

        this.profileImageBase64 = encodeImage(user.getProfileImage());
        this.aadharFrontImageBase64 = encodeImage(user.getAadharFrontImage());
        this.aadharBackImageBase64 = encodeImage(user.getAadharBackImage());
    }

    private String encodeImage(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length == 0) return null;
        return "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(imageBytes);
    }
}
