package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class ChatMessageDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 22222222222222222L;

    private UUID id;
    private UUID conversationId;
    private Role role;
    private String content;
    private Integer tokensUsed;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    ChatMessageDTO that = (ChatMessageDTO) o;
    return Objects.equals(id, that.id) && Objects.equals(conversationId, that.conversationId) && role == that.role && Objects.equals(content, that.content) && Objects.equals(tokensUsed, that.tokensUsed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), id);
  }

  @Override
  public String toString() {
    return "ChatMessageDTO{" +
        "id=" + id +
        ", conversationId=" + conversationId +
        ", role=" + role +
        ", content='" + content + '\'' +
        ", tokensUsed=" + tokensUsed +
        '}';
  }
}
