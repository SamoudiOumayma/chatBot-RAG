package com.aegis.aegis_hub_chatBot_RAG.domain;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "indexation_jobs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IndexationJob extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SourceType sourceType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status;

    private LocalDateTime startedAt;

    private LocalDateTime finishedAt;

    @Builder.Default
    private Integer chunksCount = 0;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    private String tenantId;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    IndexationJob that = (IndexationJob) o;
    return sourceType == that.sourceType && status == that.status && Objects.equals(startedAt, that.startedAt) && Objects.equals(finishedAt, that.finishedAt) && Objects.equals(chunksCount, that.chunksCount) && Objects.equals(errorMessage, that.errorMessage) && Objects.equals(tenantId, that.tenantId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), sourceType, status, startedAt, finishedAt, chunksCount, errorMessage, tenantId);
  }

  @Override
  public String toString() {
    return "IndexationJob{" +
        "sourceType=" + sourceType +
        ", status=" + status +
        ", startedAt=" + startedAt +
        ", finishedAt=" + finishedAt +
        ", chunksCount=" + chunksCount +
        ", errorMessage='" + errorMessage + '\'' +
        ", tenantId='" + tenantId + '\'' +
        '}';
  }
}
