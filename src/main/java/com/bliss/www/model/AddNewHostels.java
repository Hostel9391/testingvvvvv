package com.bliss.www.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "add_new_hostels_table")
@Data
public class AddNewHostels implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(name = "hostel_profile_image")
    private byte[] hostelProfileImage;

    @Column(name = "owner_id", nullable = false)
    private int ownerId;

    @Column(name = "hostel_name", nullable = false)
    private String hostelName;

    @Column(name = "hostel_description", columnDefinition = "TEXT")
    private String hostelDescription;

    @Column(name = "hostel_address")
    private String hostelAddress;

    private String location;

    private String city;

    @Column(name = "hostel_type")
    private String hostelType;
    
    @Column(name = "hostel_googleMapAddress")
    private String googleMapAddress;
    
     
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", referencedColumnName = "id", insertable = false, updatable = false)
    private HostelOwner hostelOwner;

    
}
