package com.bliss.www.controler;

import java.util.List;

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

import com.bliss.www.model.Notification;
import com.bliss.www.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app/"
	})
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Notification> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notification> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return service.create(notification);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Notification> update(@PathVariable Long id, @RequestBody Notification notification) {
        try {
            return ResponseEntity.ok(service.update(id, notification));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

//    @GetMapping("/hostel/{hostelId}")
//    public List<Notification> getByHostelId(@PathVariable int hostelId) {
//        return service.getByHostelId(hostelId);
//    }

    @GetMapping("/active")
    public List<Notification> getActiveNotifications() {
        return service.getActiveNotifications();
    }
    
    @GetMapping("/hostel/{hostelId}")
    public List<Notification> getByHostelId(@PathVariable int hostelId) {
        return service.getByHostelId(hostelId);
    }
}
