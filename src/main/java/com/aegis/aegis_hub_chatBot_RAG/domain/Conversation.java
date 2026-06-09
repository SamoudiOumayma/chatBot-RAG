package com.aegis.aegis_hub_chatBot_RAG.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// @Entity : dit à JPA "cette classe correspond à une table en base de données".
@Entity

// @Table(name = "conversations") : fixe le nom exact de la table SQL.
@Table(name = "conversations")

// Lombok : @Builder permet d'écrire Conversation.builder().userId("123").build()
// @NoArgsConstructor : constructeur vide, obligatoire pour JPA.
// @AllArgsConstructor : constructeur avec tous les champs, requis par @Builder.
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Conversation extends BaseEntity {

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String tenantId;

    private String title;

    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ChatMessage> messages = new ArrayList<>();

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    Conversation that = (Conversation) o;
    return Objects.equals(userId, that.userId) && Objects.equals(tenantId, that.tenantId) && Objects.equals(title, that.title) && Objects.equals(messages, that.messages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), userId, tenantId, title, messages);
  }

  @Override
  public String toString() {
    return "Conversation{" +
        "userId='" + userId + '\'' +
        ", tenantId='" + tenantId + '\'' +
        ", title='" + title + '\'' +
        ", messages=" + messages +
        '}';
  }
}
