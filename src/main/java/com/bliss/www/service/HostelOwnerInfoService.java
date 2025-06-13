package com.bliss.www.service;

import java.util.List;

import com.bliss.www.model.HostelOwnerInfo;

public interface HostelOwnerInfoService {
    HostelOwnerInfo saveHostel(HostelOwnerInfo hostel);
    List<HostelOwnerInfo> getAllHostels();
    HostelOwnerInfo getHostelById(Integer id);
    void deleteHostel(Integer id);
}
