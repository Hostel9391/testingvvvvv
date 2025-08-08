package com.bliss.www.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AadhaarFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    @Lob
    @Column(name = "front_image")
    private byte[] frontImage;

    @Lob
    @Column(name = "back_image")
    private byte[] backImage;

    @Column(name = "front_iv")
    private byte[] frontIv;

    @Column(name = "back_iv")
    private byte[] backIv;
}
