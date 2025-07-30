package com.bliss.www.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HostelOwnerDetailsDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private Long phoneNumber;
    private String email;
    private String permanentAddress;
    private String username;
    private String role;
}
