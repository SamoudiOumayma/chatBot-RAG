package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.AuditLog;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.AuditLogDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuditLogMapper extends IBaseMapper<AuditLog, AuditLogDTO> {
}
