package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
public abstract class BaseEntityDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = 64047809819718409L;

  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String createdBy;
  private boolean deleted;
  private Integer version;

  @Override
  public int hashCode() {
    return Objects.hash(getCreatedAt(), getUpdatedAt(), getCreatedBy(), isDeleted());
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BaseEntityDTO that)) {
      return false;
    }
    return isDeleted() == that.isDeleted() && Objects.equals(getCreatedAt(), that.getCreatedAt())
        && Objects.equals(getUpdatedAt(), that.getUpdatedAt()) && Objects.equals(getCreatedBy(),
        that.getCreatedBy());
  }

  @Override
  public String toString() {
    return "BaseEntityDTO{" +
        "createdAt=" + createdAt +
        ", updatedAt=" + updatedAt +
        ", createdBy=" + createdBy +
        ", deleted=" + deleted +
        '}';
  }
}
