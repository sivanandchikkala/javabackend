package com.aidrp.alerts.service;

import com.aidrp.alerts.model.Alert;
import com.aidrp.alerts.repo.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {
    private final AlertRepository repository;
    public AlertService(AlertRepository repository) { this.repository = repository; }

    public Alert create(Alert alert) { return repository.save(alert); }
    public List<Alert> list() { return repository.findAll(); }
    public Alert get(Long id) { return repository.findById(id).orElseThrow(); }
    public Alert update(Long id, Alert patch) {
        Alert a = get(id);
        if (patch.getTitle() != null) a.setTitle(patch.getTitle());
        if (patch.getDescription() != null) a.setDescription(patch.getDescription());
        if (patch.getSeverity() != null) a.setSeverity(patch.getSeverity());
        if (patch.getStatus() != null) a.setStatus(patch.getStatus());
        return repository.save(a);
    }
    public void delete(Long id) { repository.deleteById(id); }
}




