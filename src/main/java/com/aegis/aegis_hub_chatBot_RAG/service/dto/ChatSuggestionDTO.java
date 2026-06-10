package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class ChatSuggestionDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 66666666666666666L;

    private UUID id;
    private String question;
    private String category;
    private String tenantId;
    private Integer displayOrder;
    private boolean active;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ChatSuggestionDTO that = (ChatSuggestionDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id);
    }

    @Override
    public String toString() {
        return "ChatSuggestionDTO{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", category='" + category + '\'' +
                ", tenantId='" + tenantId + '\'' +
                ", displayOrder=" + displayOrder +
                ", active=" + active +
                '}';
    }
}
