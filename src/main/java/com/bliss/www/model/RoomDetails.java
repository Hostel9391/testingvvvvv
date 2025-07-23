package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "roomdetails_table")
@Data
public class RoomDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer hostelId;

    @Column(name = "roomNo", length = 50)
    private String roomNo;

    private Integer capacity;

    private Integer fees;

    private Boolean isDeleted = false;

    // Constructors
    public RoomDetails() {}

    public RoomDetails(Integer hostelId, String roomNo, Integer capacity, Integer fees, Boolean isDeleted) {
        this.hostelId = hostelId;
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.fees = fees;
        this.isDeleted = isDeleted;
    }

     
}