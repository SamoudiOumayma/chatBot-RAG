package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.AuditLog;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.AuditLogMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IAuditLogRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IAuditLogService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.AuditLogDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogServiceImpl implements IAuditLogService {

    private final IAuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;

    @Override
    public AuditLogDTO create(AuditLogDTO dto) {
        log.info("Creating audit log for userId={}, tenantId={}", dto.getUserId(), dto.getTenantId());
        AuditLog auditLog = auditLogMapper.toEntity(dto);
        if (auditLog.getTimestamp() == null) {
            auditLog.setTimestamp(LocalDateTime.now());
        }
        AuditLog saved = auditLogRepository.save(auditLog);
        log.debug("AuditLog created with id={}", saved.getId());
        return auditLogMapper.toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AuditLogDTO getById(UUID id) {
        log.info("Fetching audit log id={}", id);
        AuditLog auditLog = auditLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AuditLog", id));
        return auditLogMapper.toDTO(auditLog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDTO> getAll() {
        log.info("Fetching all audit logs");
        List<AuditLog> logs = auditLogRepository.findAll();
        log.debug("Found {} audit logs", logs.size());
        return auditLogMapper.toDTO(logs);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting audit log id={}", id);
        auditLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AuditLog", id));
        auditLogRepository.delete(id);
        log.debug("AuditLog id={} soft-deleted", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDTO> getByUserId(String userId) {
        log.info("Fetching audit logs for userId={}", userId);
        List<AuditLog> logs = auditLogRepository.findByUserId(userId);
        log.debug("Found {} audit logs for userId={}", logs.size(), userId);
        return auditLogMapper.toDTO(logs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDTO> getByTenantId(String tenantId) {
        log.info("Fetching audit logs for tenantId={}", tenantId);
        List<AuditLog> logs = auditLogRepository.findByTenantId(tenantId);
        log.debug("Found {} audit logs for tenantId={}", logs.size(), tenantId);
        return auditLogMapper.toDTO(logs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDTO> getByTenantIdAndProvider(String tenantId, LlmProvider provider) {
        log.info("Fetching audit logs for tenantId={}, provider={}", tenantId, provider);
        List<AuditLog> logs = auditLogRepository.findByTenantIdAndProvider(tenantId, provider);
        log.debug("Found {} audit logs for tenantId={} provider={}", logs.size(), tenantId, provider);
        return auditLogMapper.toDTO(logs);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDTO> getByTenantIdAndTimestampBetween(String tenantId, LocalDateTime from, LocalDateTime to) {
        log.info("Fetching audit logs for tenantId={} between {} and {}", tenantId, from, to);
        List<AuditLog> logs = auditLogRepository.findByTenantIdAndTimestampBetween(tenantId, from, to);
        log.debug("Found {} audit logs in period for tenantId={}", logs.size(), tenantId);
        return auditLogMapper.toDTO(logs);
    }
}
