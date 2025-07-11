package com.bliss.www.dto;

import java.util.List;

public class ImageUploadRequest {

    private Integer hostelid;
    private List<String> images;

    public ImageUploadRequest() {}

    public Integer getHostelid() {
        return hostelid;
    }

    public void setHostelid(Integer hostelid) {
        this.hostelid = hostelid;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }
}
