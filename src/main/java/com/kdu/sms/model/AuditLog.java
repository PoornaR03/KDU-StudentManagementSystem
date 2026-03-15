package com.kdu.sms.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_type", length = 50)
    private String entityType;   // STUDENT, COURSE

    @Column(name = "entity_id")
    private Long entityId;

    @Column(name = "action", length = 30)
    private String action;       // CREATE, UPDATE, DELETE

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "performed_by", length = 100)
    @Builder.Default
    private String performedBy = "SYSTEM";

    @Column(name = "performed_at")
    @Builder.Default
    private LocalDateTime performedAt = LocalDateTime.now();

    @Column(name = "old_value", columnDefinition = "TEXT")
    private String oldValue;

    @Column(name = "new_value", columnDefinition = "TEXT")
    private String newValue;
}
