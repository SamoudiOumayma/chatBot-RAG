package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.IndexationJobDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IIndexationJobService {

    IndexationJobDTO create(IndexationJobDTO dto);

    IndexationJobDTO update(UUID id, IndexationJobDTO dto);

    IndexationJobDTO getById(UUID id);

    List<IndexationJobDTO> getAll();

    void delete(UUID id);

    List<IndexationJobDTO> getByStatus(JobStatus status);

    List<IndexationJobDTO> getByTenantId(String tenantId);

    List<IndexationJobDTO> getBySourceType(SourceType sourceType);

    List<IndexationJobDTO> getByTenantIdAndStatus(String tenantId, JobStatus status);

    List<IndexationJobDTO> getActiveJobs();

    Optional<IndexationJobDTO> findLastSuccessfulJob(SourceType sourceType, String tenantId);
}
