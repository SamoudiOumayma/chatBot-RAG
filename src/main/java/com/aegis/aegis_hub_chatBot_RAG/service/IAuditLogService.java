package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.AuditLogDTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface IAuditLogService {

    AuditLogDTO create(AuditLogDTO dto);

    AuditLogDTO getById(UUID id);

    List<AuditLogDTO> getAll();

    void delete(UUID id);

    List<AuditLogDTO> getByUserId(String userId);

    List<AuditLogDTO> getByTenantId(String tenantId);

    List<AuditLogDTO> getByTenantIdAndProvider(String tenantId, LlmProvider provider);

    List<AuditLogDTO> getByTenantIdAndTimestampBetween(String tenantId, LocalDateTime from, LocalDateTime to);
}
