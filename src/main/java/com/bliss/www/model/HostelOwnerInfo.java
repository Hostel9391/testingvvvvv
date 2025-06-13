package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hostelowner_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HostelOwnerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "hostel_owner_id")
    private Integer hostelOwnerId;

    @Column(name = "hostel_name", length = 100)
    private String hostelName;

    @Column(name = "hostel_type")
    private Integer hostelType;

    @Column(name = "hostel_adress", columnDefinition = "TEXT")
    private String hostelAdress;

    @Column(length = 100)
    private String location;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}