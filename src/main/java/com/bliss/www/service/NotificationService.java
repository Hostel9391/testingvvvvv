package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bliss.www.model.Notification;
import com.bliss.www.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public Optional<Notification> getById(Long id) {
        return repository.findById(id);
    }

    public Notification create(Notification notification) {
        return repository.save(notification);
    }

    public Notification update(Long id, Notification updated) {
        return repository.findById(id).map(existing -> {
            existing.setText(updated.getText());
            existing.setHostelId(updated.getHostelId());
            existing.setActive(updated.isActive());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Notification not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

//    public List<Notification> getByHostelId(int hostelId) {
//        return repository.findByHostelId(hostelId);
//    }

    public List<Notification> getActiveNotifications() {
        return repository.findByIsActive(true);
    }
    
    public List<Notification> getByHostelId(int hostelId) {
        return repository.findByHostelId(hostelId);
    }
}
