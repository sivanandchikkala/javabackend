package com.aidrp.resources.model;

import com.aidrp.common.model.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "allocations")
public class Allocation extends BaseEntity {
    @ManyToOne(optional = false)
    private ResourceItem resource;
    @Column(nullable = false)
    private int quantity;
    private String assignedTo; // could be team or user
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    public enum Status { PENDING, APPROVED, DISPATCHED, COMPLETED, CANCELLED }

    public ResourceItem getResource() { return resource; }
    public void setResource(ResourceItem resource) { this.resource = resource; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}




