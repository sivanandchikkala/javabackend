package com.aidrp.ingestion.web;

import com.aidrp.common.ApiResponse;
import com.aidrp.ingestion.model.IngestionRecord;
import com.aidrp.ingestion.service.IngestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingestion")
public class IngestionController {
    private final IngestionService service;
    public IngestionController(IngestionService service) { this.service = service; }

    public static class IngestRequest { public String source; public String payload; }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('OPERATOR')")
    public ResponseEntity<ApiResponse<IngestionRecord>> ingest(@RequestBody IngestRequest req) {
        return ResponseEntity.ok(ApiResponse.ok(service.ingest(req.source, req.payload)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<IngestionRecord>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.list()));
    }
}




