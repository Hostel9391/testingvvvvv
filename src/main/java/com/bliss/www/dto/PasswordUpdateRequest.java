package com.bliss.www.dto;

import lombok.Data;

@Data
public class PasswordUpdateRequest {
    private String did;
    private String password;
}