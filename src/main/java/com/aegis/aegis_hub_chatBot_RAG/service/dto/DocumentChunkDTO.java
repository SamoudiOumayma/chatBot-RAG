package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class DocumentChunkDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 55555555555555555L;

    private UUID id;
    private String content;
    private String source;
    private SourceType sourceType;
    private String tenantId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        DocumentChunkDTO that = (DocumentChunkDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id);
    }

    @Override
    public String toString() {
        return "DocumentChunkDTO{" +
                "id=" + id +
                ", source='" + source + '\'' +
                ", sourceType=" + sourceType +
                ", tenantId='" + tenantId + '\'' +
                '}';
    }
}
