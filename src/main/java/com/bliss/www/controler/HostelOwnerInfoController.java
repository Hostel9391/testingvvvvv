package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.HostelOwnerInfo;
import com.bliss.www.service.HostelOwnerInfoService;

@RestController
@RequestMapping("/api/hostel-owner-info")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app"
	})
public class HostelOwnerInfoController {

    @Autowired
    private HostelOwnerInfoService service;

    @PostMapping
    public ResponseEntity<HostelOwnerInfo> create(@RequestBody HostelOwnerInfo info) {
        return ResponseEntity.ok(service.save(info));
    }

    @GetMapping
    public ResponseEntity<List<HostelOwnerInfo>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HostelOwnerInfo> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/owner/{hostelOwnerId}")
    public ResponseEntity<List<HostelOwnerInfo>> getByHostelOwnerId(@PathVariable Integer hostelOwnerId) {
        return ResponseEntity.ok(service.getByHostelOwnerId(hostelOwnerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HostelOwnerInfo> update(@PathVariable Integer id, @RequestBody HostelOwnerInfo updatedInfo) {
        try {
            return ResponseEntity.ok(service.update(id, updatedInfo));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
