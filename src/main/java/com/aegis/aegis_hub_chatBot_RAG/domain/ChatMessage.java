package com.aegis.aegis_hub_chatBot_RAG.domain;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name = "chat_messages")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private Integer tokensUsed;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    ChatMessage that = (ChatMessage) o;
    return Objects.equals(conversation, that.conversation) && role == that.role && Objects.equals(content, that.content) && Objects.equals(tokensUsed, that.tokensUsed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), conversation, role, content, tokensUsed);
  }

  @Override
  public String toString() {
    return "ChatMessage{" +
        "conversation=" + conversation +
        ", role=" + role +
        ", content='" + content + '\'' +
        ", tokensUsed=" + tokensUsed +
        '}';
  }
}
