package com.aegis.aegis_hub_chatBot_RAG.service.dto;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class IndexationJobDTO extends BaseEntityDTO {

    @Serial
    private static final long serialVersionUID = 33333333333333333L;

    private UUID id;
    private SourceType sourceType;
    private JobStatus status;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private Integer chunksCount;
    private String errorMessage;
    private String tenantId;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    if (!super.equals(o)) return false;
    IndexationJobDTO that = (IndexationJobDTO) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), id);
  }

  @Override
  public String toString() {
    return "IndexationJobDTO{" +
        "id=" + id +
        ", sourceType=" + sourceType +
        ", status=" + status +
        ", startedAt=" + startedAt +
        ", finishedAt=" + finishedAt +
        ", chunksCount=" + chunksCount +
        ", errorMessage='" + errorMessage + '\'' +
        ", tenantId='" + tenantId + '\'' +
        '}';
  }
}
