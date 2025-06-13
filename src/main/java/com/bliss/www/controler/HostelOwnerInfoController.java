package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.HostelOwnerInfo;
import com.bliss.www.service.HostelOwnerInfoService;

@RestController
@RequestMapping("/api/hostelsowner")
public class HostelOwnerInfoController {

    @Autowired
    private HostelOwnerInfoService service;

    @PostMapping
    public HostelOwnerInfo createHostel(@RequestBody HostelOwnerInfo hostel) {
        return service.saveHostel(hostel);
    }

    @GetMapping
    public List<HostelOwnerInfo> getAllHostels() {
        return service.getAllHostels();
    }

    @GetMapping("/{id}")
    public HostelOwnerInfo getHostelById(@PathVariable Integer id) {
        return service.getHostelById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteHostel(@PathVariable Integer id) {
        service.deleteHostel(id);
    }
}
