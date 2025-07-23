package com.bliss.www.controler;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.HostelFeatures;
import com.bliss.www.service.HostelFeaturesService;

@RestController
@RequestMapping("/api/hostel-features")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
public class HostelFeaturesController {

    private final HostelFeaturesService service;

    public HostelFeaturesController(HostelFeaturesService service) {
        this.service = service;
    }

    // ✅ This method creates or updates based on hostelId
    @PostMapping
    public HostelFeatures createOrUpdate(@RequestBody HostelFeatures features) {
        List<HostelFeatures> existingList = service.getByHostelId(features.getHostelId());

        if (existingList != null && !existingList.isEmpty()) {
            // Assumes one feature per hostelId — pick the first one
            HostelFeatures existing = existingList.get(0);
            return service.update(existing.getId(), features);
        } else {
            return service.create(features);
        }
    }

    @GetMapping
    public List<HostelFeatures> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public HostelFeatures getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/hostel/{hostelId}")
    public List<HostelFeatures> getByHostelId(@PathVariable int hostelId) {
        return service.getByHostelId(hostelId);
    }

    @PutMapping("/{id}")
    public HostelFeatures update(@PathVariable Long id, @RequestBody HostelFeatures features) {
        return service.update(id, features);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
