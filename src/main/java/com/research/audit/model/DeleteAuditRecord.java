package com.research.audit.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "delete_audit_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeleteAuditRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String entityType;
    
    @Column(nullable = false)
    private Long entityId;
    
    @Column(nullable = false)
    private String entityName;
    
    @Column(nullable = false)
    private String deletedBy;
    
    @Column(nullable = false)
    private LocalDateTime deletedAt;
    
    @Column(columnDefinition = "TEXT")
    private String entityData;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime auditedAt;
    
    @Column
    private String ipAddress;
    
    @Column
    private String userAgent;
}

