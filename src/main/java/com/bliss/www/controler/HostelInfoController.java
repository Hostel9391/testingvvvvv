// package com.bliss.www.controler;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.bliss.www.model.HostelInfo;
//import com.bliss.www.service.HostelInfoService;
//
//@CrossOrigin(origins = "https://hostelmobileapp.netlify.app/")
//@ComponentScan(basePackages = {"com.bliss.www.controller", "com.bliss.www.service"})
//@RestController
//@RequestMapping("/api/hostelinfo")
//public class HostelInfoController {
//
//	@Autowired
//    private HostelInfoService hostelInfoService;
//
//    @GetMapping("/get/hostelinfo")
//    public List<HostelInfo> getAllHostelInfo() {
//        return hostelInfoService.getAllHostelInfo();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<HostelInfo> getHostelInfoById(@PathVariable Long id) {
//        HostelInfo hostelInfo = hostelInfoService.getHostelInfoById(id);
//        return ResponseEntity.ok(hostelInfo);
//    }
//
//    @PostMapping("/add/hostelinfo")
//    public HostelInfo createHostelInfo(@RequestBody HostelInfo hostelInfo) {
//        return hostelInfoService.createHostelInfo(hostelInfo);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<HostelInfo> updateHostelInfo(@PathVariable Long id, @RequestBody HostelInfo hostelInfo) {
//        HostelInfo updatedHostelInfo = hostelInfoService.updateHostelInfo(id, hostelInfo);
//        return ResponseEntity.ok(updatedHostelInfo);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteHostelInfo(@PathVariable Long id) {
//        hostelInfoService.deleteHostelInfo(id);
//        return ResponseEntity.noContent().build();
//    }
//    @GetMapping("/api/hostels/{hostelName}")
//    public List<HostelInfo> getHostelsByHostelName(@PathVariable String hostelName) {
//        return hostelInfoService.getHostelInfoByHostelName(hostelName);
//    }
//}