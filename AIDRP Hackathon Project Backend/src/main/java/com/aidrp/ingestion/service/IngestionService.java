package com.aidrp.ingestion.service;

import com.aidrp.ingestion.model.IngestionRecord;
import com.aidrp.ingestion.repo.IngestionRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngestionService {
    private final IngestionRecordRepository repository;
    public IngestionService(IngestionRecordRepository repository) { this.repository = repository; }

    public IngestionRecord ingest(String source, String payload) {
        IngestionRecord rec = new IngestionRecord();
        rec.setSource(source);
        rec.setPayload(payload);
        rec.setStatus(IngestionRecord.Status.RECEIVED);
        return repository.save(rec);
    }
    public List<IngestionRecord> list() { return repository.findAll(); }
}




