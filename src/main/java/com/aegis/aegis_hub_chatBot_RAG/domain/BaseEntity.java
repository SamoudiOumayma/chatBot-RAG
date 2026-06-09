package com.aegis.aegis_hub_chatBot_RAG.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
@JsonIgnoreProperties(allowGetters = true, value = {"createdAt", "updatedAt", "version", "createdBy"})
public abstract class BaseEntity implements Serializable {

  @Serial
  private static final long serialVersionUID = 64067809859718409L;

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @CreatedDate
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  @LastModifiedDate
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @Column(nullable = false)
  private boolean deleted;

  @Column(name = "created_by", nullable = true)
  private String createdBy;

  @Version
  @Column(nullable = false)
  private Integer version = 1;

  @PreUpdate
  void preUpdate() {
    this.setUpdatedAt(LocalDateTime.now());
    this.setVersion(this.getVersion() + 1);
  }

  @PrePersist
  void onCreate() {
    this.setCreatedAt(LocalDateTime.now());
    this.setUpdatedAt(LocalDateTime.now());
    this.setDeleted(false);
    this.setVersion(1);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getCreatedAt(), getUpdatedAt(), getCreatedBy(), isDeleted());
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BaseEntity that)) {
      return false;
    }
    return isDeleted() == that.isDeleted()
        && Objects.equals(getCreatedAt(), that.getCreatedAt())
        && Objects.equals(getUpdatedAt(), that.getUpdatedAt())
        && Objects.equals(getCreatedBy(), that.getCreatedBy());
  }

  @Override
  public String toString() {
    return "BaseEntity{" +
        "createdAt=" + createdAt +
        ", updatedAt=" + updatedAt +
        ", deleted=" + deleted +
        ", createdBy='" + createdBy + '\'' +
        ", version=" + version +
        '}';
  }
}
