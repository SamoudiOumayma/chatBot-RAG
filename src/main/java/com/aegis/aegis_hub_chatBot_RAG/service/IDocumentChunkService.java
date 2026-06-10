package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.DocumentChunkDTO;

import java.util.List;
import java.util.UUID;

public interface IDocumentChunkService {

    DocumentChunkDTO create(DocumentChunkDTO dto);

    DocumentChunkDTO update(UUID id, DocumentChunkDTO dto);

    DocumentChunkDTO getById(UUID id);

    List<DocumentChunkDTO> getAll();

    void delete(UUID id);

    void deleteBySource(String source);

    List<DocumentChunkDTO> getByTenantId(String tenantId);

    List<DocumentChunkDTO> getBySourceType(SourceType sourceType);

    List<DocumentChunkDTO> getBySource(String source);

    List<DocumentChunkDTO> getBySourceTypeAndTenantId(SourceType sourceType, String tenantId);

    long countBySource(String source);
}
