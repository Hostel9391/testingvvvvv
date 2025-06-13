//package com.bliss.www.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.bliss.www.model.HostelInfo;
//import com.bliss.www.repository.HostelInfoRepository;
//
//@Service
//public class HostelInfoService {
//
//	@Autowired
//    private HostelInfoRepository hostelInfoRepository;
//
//    public List<HostelInfo> getAllHostelInfo() {
//        return hostelInfoRepository.findAll();
//    }
//
//    public HostelInfo getHostelInfoById(Long id) {
//        return hostelInfoRepository.findById(id).orElse(null);
//    }
//
//    public HostelInfo createHostelInfo(HostelInfo hostelInfo) {
//        return hostelInfoRepository.save(hostelInfo);
//    }
//
//    public HostelInfo updateHostelInfo(Long id, HostelInfo hostelInfo) {
//        hostelInfo.setId(id);
//        return hostelInfoRepository.save(hostelInfo);
//    }
//
//    public void deleteHostelInfo(Long id) {
//        hostelInfoRepository.deleteById(id);
//    }
//    public List<HostelInfo> getHostelInfoByHostelName(String hostelName) {
//        return hostelInfoRepository.findByHostelName(hostelName);
//    }
//	 
//}