package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class ConversationDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 11111111111111111L;

    private UUID id;
    private String userId;
    private String tenantId;
    private String title;
    private LocalDateTime updatedAt;
    private boolean deleted;
    private List<ChatMessageDTO> messages = new ArrayList<>();

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    ConversationDTO that = (ConversationDTO) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), id);
  }

  @Override
  public String toString() {
    return "ConversationDTO{" +
        "id=" + id +
        ", userId='" + userId + '\'' +
        ", tenantId='" + tenantId + '\'' +
        ", title='" + title + '\'' +
        ", updatedAt=" + updatedAt +
        ", deleted=" + deleted +
        ", messages=" + messages +
        '}';
  }
}
