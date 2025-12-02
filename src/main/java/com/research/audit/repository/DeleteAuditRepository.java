package com.research.audit.repository;

import com.research.audit.model.DeleteAuditRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeleteAuditRepository extends JpaRepository<DeleteAuditRecord, Long> {
    List<DeleteAuditRecord> findByEntityType(String entityType);
    List<DeleteAuditRecord> findByDeletedBy(String deletedBy);
}

