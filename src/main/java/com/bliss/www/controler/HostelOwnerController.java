package com.bliss.www.controler;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.HostelOwner;
import com.bliss.www.service.HostelOwnerService;

@RestController
@RequestMapping("/api/hostel-owners")
public class HostelOwnerController {

    @Autowired
    private HostelOwnerService service;

    @PostMapping
    public HostelOwner createOwner(@RequestBody HostelOwner owner) {
        return service.createOwner(owner);
    }

    @GetMapping("/getAll")
    public List<HostelOwner> getAllOwners() {
        return service.getAllOwners();
    }

    @GetMapping("/{id}")
    public Optional<HostelOwner> getOwnerById(@PathVariable Integer id) {
        return service.getOwnerById(id);
    }

    @PutMapping("/{id}")
    public HostelOwner updateOwner(@PathVariable Integer id, @RequestBody HostelOwner owner) {
        return service.updateOwner(id, owner);
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable Integer id) {
        service.deleteOwner(id);
    }
}
