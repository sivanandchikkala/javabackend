package com.aidrp.resources.web;

import com.aidrp.common.ApiResponse;
import com.aidrp.resources.model.Allocation;
import com.aidrp.resources.model.ResourceItem;
import com.aidrp.resources.service.ResourceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
    private final ResourceService service;
    public ResourceController(ResourceService service) { this.service = service; }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('OPERATOR')")
    public ResponseEntity<ApiResponse<ResourceItem>> add(@RequestBody ResourceItem item) {
        return ResponseEntity.ok(ApiResponse.ok(service.addResource(item)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ResourceItem>>> list() { return ResponseEntity.ok(ApiResponse.ok(service.listResources())); }

    public static class AllocationRequest {
        public Long resourceId; public int quantity; public String assignedTo;
    }

    @PostMapping("/allocate")
    @PreAuthorize("hasRole('ADMIN') or hasRole('OPERATOR')")
    public ResponseEntity<ApiResponse<Allocation>> allocate(@RequestBody AllocationRequest req) {
        return ResponseEntity.ok(ApiResponse.ok(service.allocate(req.resourceId, req.quantity, req.assignedTo)));
    }

    @GetMapping("/allocations")
    public ResponseEntity<ApiResponse<List<Allocation>>> allocations() { return ResponseEntity.ok(ApiResponse.ok(service.listAllocations())); }
}




