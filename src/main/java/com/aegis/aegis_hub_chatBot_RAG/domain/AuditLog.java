package com.aegis.aegis_hub_chatBot_RAG.domain;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Enregistre chaque interaction utilisateur avec le chatbot à des fins d'audit et d'analytics.
 * Chaque ligne représente une question posée par un utilisateur d'un tenant donné.
 */
@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog extends BaseEntity {

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String tenantId;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String question;

    /**
     * Tables / sources consultées, sérialisées en JSON.
     * Exemple : ["device_management.devices","AegisHub_Description.txt"]
     * JSONB : stockage binaire PostgreSQL, indexable et performant.
     */
    @Column(columnDefinition = "JSONB")
    private String sources;

    @Enumerated(EnumType.STRING)
    private LlmProvider provider;

    private Long responseTimeMs;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AuditLog that = (AuditLog) o;
        return Objects.equals(userId, that.userId)
                && Objects.equals(tenantId, that.tenantId)
                && Objects.equals(timestamp, that.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), userId, tenantId, timestamp);
    }

    @Override
    public String toString() {
        return "AuditLog{" +
                "userId='" + userId + '\'' +
                ", tenantId='" + tenantId + '\'' +
                ", provider=" + provider +
                ", responseTimeMs=" + responseTimeMs +
                ", timestamp=" + timestamp +
                '}';
    }
}
