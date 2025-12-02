package com.research.audit.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.research.audit.model.DeleteAuditRecord;
import com.research.audit.repository.DeleteAuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditMessageConsumer {
    
    private final DeleteAuditRepository auditRepository;
    private final ObjectMapper objectMapper;
    
    @RabbitListener(queues = "${rabbitmq.queue.delete-audit}")
    public void consumeDeleteAuditMessage(Map<String, Object> auditData) {
        try {
            log.info("Received delete audit message for entity: {} with id: {}", 
                    auditData.get("entityType"), auditData.get("entityId"));
            
            DeleteAuditRecord auditRecord = DeleteAuditRecord.builder()
                    .entityType((String) auditData.get("entityType"))
                    .entityId(((Number) auditData.get("entityId")).longValue())
                    .entityName((String) auditData.get("entityName"))
                    .deletedBy((String) auditData.get("deletedBy"))
                    .deletedAt(LocalDateTime.parse((String) auditData.get("deletedAt")))
                    .entityData(objectMapper.writeValueAsString(auditData.get("data")))
                    .build();
            
            auditRepository.save(auditRecord);
            log.info("Delete audit record saved successfully with id: {}", auditRecord.getId());
            
        } catch (Exception e) {
            log.error("Error processing delete audit message: {}", e.getMessage(), e);
        }
    }
}

