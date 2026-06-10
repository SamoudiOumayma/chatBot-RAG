package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.IndexationJob;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.IndexationJobMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IIndexationJobRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IIndexationJobService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.IndexationJobDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class IndexationJobServiceImpl implements IIndexationJobService {

    private final IIndexationJobRepository indexationJobRepository;
    private final IndexationJobMapper indexationJobMapper;

    @Override
    public IndexationJobDTO create(IndexationJobDTO dto) {
        log.info("Creating indexation job sourceType={}, tenantId={}", dto.getSourceType(), dto.getTenantId());
        IndexationJob job = indexationJobMapper.toEntity(dto);
        IndexationJob saved = indexationJobRepository.save(job);
        log.debug("IndexationJob created with id={}", saved.getId());
        return indexationJobMapper.toDTO(saved);
    }

    @Override
    public IndexationJobDTO update(UUID id, IndexationJobDTO dto) {
        log.info("Updating indexation job id={}", id);
        IndexationJob existing = indexationJobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IndexationJob", id));
        existing.setStatus(dto.getStatus());
        existing.setStartedAt(dto.getStartedAt());
        existing.setFinishedAt(dto.getFinishedAt());
        existing.setChunksCount(dto.getChunksCount());
        existing.setErrorMessage(dto.getErrorMessage());
        IndexationJob updated = indexationJobRepository.save(existing);
        log.debug("IndexationJob id={} updated to status={}", id, updated.getStatus());
        return indexationJobMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public IndexationJobDTO getById(UUID id) {
        log.info("Fetching indexation job id={}", id);
        IndexationJob job = indexationJobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IndexationJob", id));
        return indexationJobMapper.toDTO(job);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getAll() {
        log.info("Fetching all indexation jobs");
        List<IndexationJob> jobs = indexationJobRepository.findAll();
        log.debug("Found {} indexation jobs", jobs.size());
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting indexation job id={}", id);
        indexationJobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IndexationJob", id));
        indexationJobRepository.delete(id);
        log.debug("IndexationJob id={} soft-deleted", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getByStatus(JobStatus status) {
        log.info("Fetching indexation jobs with status={}", status);
        List<IndexationJob> jobs = indexationJobRepository.findByStatus(status);
        log.debug("Found {} jobs with status={}", jobs.size(), status);
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getByTenantId(String tenantId) {
        log.info("Fetching indexation jobs for tenantId={}", tenantId);
        List<IndexationJob> jobs = indexationJobRepository.findByTenantId(tenantId);
        log.debug("Found {} jobs for tenantId={}", jobs.size(), tenantId);
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getBySourceType(SourceType sourceType) {
        log.info("Fetching indexation jobs with sourceType={}", sourceType);
        List<IndexationJob> jobs = indexationJobRepository.findBySourceType(sourceType);
        log.debug("Found {} jobs with sourceType={}", jobs.size(), sourceType);
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getByTenantIdAndStatus(String tenantId, JobStatus status) {
        log.info("Fetching indexation jobs for tenantId={}, status={}", tenantId, status);
        List<IndexationJob> jobs = indexationJobRepository.findByTenantIdAndStatus(tenantId, status);
        log.debug("Found {} jobs for tenantId={} status={}", jobs.size(), tenantId, status);
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IndexationJobDTO> getActiveJobs() {
        log.info("Fetching active indexation jobs (PENDING/RUNNING)");
        List<IndexationJob> jobs = indexationJobRepository.findActiveJobs();
        log.debug("Found {} active jobs", jobs.size());
        return indexationJobMapper.toDTO(jobs);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IndexationJobDTO> findLastSuccessfulJob(SourceType sourceType, String tenantId) {
        log.info("Fetching last successful job for sourceType={}, tenantId={}", sourceType, tenantId);
        return indexationJobRepository.findLastSuccessfulJob(sourceType, tenantId)
                .map(indexationJobMapper::toDTO);
    }
}
