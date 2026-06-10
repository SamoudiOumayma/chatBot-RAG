package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class AuditLogDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 44444444444444444L;

    private UUID id;
    private String userId;
    private String tenantId;
    private String question;
    private String sources;
    private LlmProvider provider;
    private Long responseTimeMs;
    private LocalDateTime timestamp;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AuditLogDTO that = (AuditLogDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id);
    }

    @Override
    public String toString() {
        return "AuditLogDTO{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", tenantId='" + tenantId + '\'' +
                ", provider=" + provider +
                ", responseTimeMs=" + responseTimeMs +
                ", timestamp=" + timestamp +
                '}';
    }
}
