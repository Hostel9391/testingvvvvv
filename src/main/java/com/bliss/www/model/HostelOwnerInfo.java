package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "hostelowner_info")
@Data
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
    
    @Column(length = 100)
    private String city;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

}