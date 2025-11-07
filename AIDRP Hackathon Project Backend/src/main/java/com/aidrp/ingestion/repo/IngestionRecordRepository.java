package com.aidrp.ingestion.repo;

import com.aidrp.ingestion.model.IngestionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngestionRecordRepository extends JpaRepository<IngestionRecord, Long> {}




