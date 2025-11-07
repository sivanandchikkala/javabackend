package com.aidrp.resources.service;

import com.aidrp.resources.model.Allocation;
import com.aidrp.resources.model.ResourceItem;
import com.aidrp.resources.repo.AllocationRepository;
import com.aidrp.resources.repo.ResourceItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {
    private final ResourceItemRepository resourceRepo;
    private final AllocationRepository allocationRepo;

    public ResourceService(ResourceItemRepository resourceRepo, AllocationRepository allocationRepo) {
        this.resourceRepo = resourceRepo;
        this.allocationRepo = allocationRepo;
    }

    public ResourceItem addResource(ResourceItem item) { return resourceRepo.save(item); }
    public List<ResourceItem> listResources() { return resourceRepo.findAll(); }
    public Allocation allocate(Long resourceId, int quantity, String assignedTo) {
        ResourceItem item = resourceRepo.findById(resourceId).orElseThrow();
        if (quantity <= 0 || item.getQuantity() < quantity) throw new IllegalArgumentException("Insufficient quantity");
        item.setQuantity(item.getQuantity() - quantity);
        resourceRepo.save(item);
        Allocation a = new Allocation();
        a.setResource(item);
        a.setQuantity(quantity);
        a.setAssignedTo(assignedTo);
        a.setStatus(Allocation.Status.APPROVED);
        return allocationRepo.save(a);
    }
    public List<Allocation> listAllocations() { return allocationRepo.findAll(); }
}




