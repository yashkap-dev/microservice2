package com.research.audit.controller;

import com.research.audit.model.DeleteAuditRecord;
import com.research.audit.repository.DeleteAuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class AuditController {
    
    private final DeleteAuditRepository auditRepository;
    
    @GetMapping("/deletes")
    public ResponseEntity<List<DeleteAuditRecord>> getAllDeleteAudits() {
        log.info("Fetching all delete audit records");
        return ResponseEntity.ok(auditRepository.findAll());
    }
    
    @GetMapping("/deletes/entity/{entityType}")
    public ResponseEntity<List<DeleteAuditRecord>> getAuditsByEntityType(@PathVariable String entityType) {
        log.info("Fetching delete audits for entity type: {}", entityType);
        return ResponseEntity.ok(auditRepository.findByEntityType(entityType));
    }
    
    @GetMapping("/deletes/user/{username}")
    public ResponseEntity<List<DeleteAuditRecord>> getAuditsByUser(@PathVariable String username) {
        log.info("Fetching delete audits by user: {}", username);
        return ResponseEntity.ok(auditRepository.findByDeletedBy(username));
    }
    
    @GetMapping("/deletes/{id}")
    public ResponseEntity<DeleteAuditRecord> getAuditById(@PathVariable Long id) {
        log.info("Fetching delete audit with id: {}", id);
        return auditRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

