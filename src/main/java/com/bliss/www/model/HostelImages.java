package com.bliss.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hostel_image_Table")
public class HostelImages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer hostelid;

    @Column(columnDefinition = "TEXT") // Can store long base64 strings
    private String image;

    public HostelImages() {}

    public HostelImages(Integer hostelid, String image) {
        this.hostelid = hostelid;
        this.image = image;
    }

    public Long getId() {
        return id;
    }

    public Integer getHostelid() {
        return hostelid;
    }

    public void setHostelid(Integer hostelid) {
        this.hostelid = hostelid;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
