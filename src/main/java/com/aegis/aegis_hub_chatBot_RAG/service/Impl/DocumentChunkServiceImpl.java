package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.DocumentChunk;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.DocumentChunkMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IDocumentChunkRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IDocumentChunkService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.DocumentChunkDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class DocumentChunkServiceImpl implements IDocumentChunkService {

    private final IDocumentChunkRepository documentChunkRepository;
    private final DocumentChunkMapper documentChunkMapper;

    @Override
    public DocumentChunkDTO create(DocumentChunkDTO dto) {
        log.info("Creating document chunk source={}, sourceType={}", dto.getSource(), dto.getSourceType());
        DocumentChunk chunk = documentChunkMapper.toEntity(dto);
        DocumentChunk saved = documentChunkRepository.save(chunk);
        log.debug("DocumentChunk created with id={}", saved.getId());
        return documentChunkMapper.toDTO(saved);
    }

    @Override
    public DocumentChunkDTO update(UUID id, DocumentChunkDTO dto) {
        log.info("Updating document chunk id={}", id);
        DocumentChunk existing = documentChunkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DocumentChunk", id));
        existing.setContent(dto.getContent());
        existing.setSource(dto.getSource());
        existing.setSourceType(dto.getSourceType());
        existing.setTenantId(dto.getTenantId());
        DocumentChunk updated = documentChunkRepository.save(existing);
        log.debug("DocumentChunk id={} updated", id);
        return documentChunkMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentChunkDTO getById(UUID id) {
        log.info("Fetching document chunk id={}", id);
        DocumentChunk chunk = documentChunkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DocumentChunk", id));
        return documentChunkMapper.toDTO(chunk);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentChunkDTO> getAll() {
        log.info("Fetching all document chunks");
        List<DocumentChunk> chunks = documentChunkRepository.findAll();
        log.debug("Found {} document chunks", chunks.size());
        return documentChunkMapper.toDTO(chunks);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting document chunk id={}", id);
        documentChunkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DocumentChunk", id));
        documentChunkRepository.delete(id);
        log.debug("DocumentChunk id={} soft-deleted", id);
    }

    @Override
    public void deleteBySource(String source) {
        log.info("Soft-deleting all chunks for source={}", source);
        long count = documentChunkRepository.countBySource(source);
        documentChunkRepository.deleteBySource(source);
        log.debug("Soft-deleted {} chunks for source={}", count, source);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentChunkDTO> getByTenantId(String tenantId) {
        log.info("Fetching document chunks for tenantId={}", tenantId);
        List<DocumentChunk> chunks = documentChunkRepository.findByTenantId(tenantId);
        log.debug("Found {} chunks for tenantId={}", chunks.size(), tenantId);
        return documentChunkMapper.toDTO(chunks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentChunkDTO> getBySourceType(SourceType sourceType) {
        log.info("Fetching document chunks with sourceType={}", sourceType);
        List<DocumentChunk> chunks = documentChunkRepository.findBySourceType(sourceType);
        log.debug("Found {} chunks with sourceType={}", chunks.size(), sourceType);
        return documentChunkMapper.toDTO(chunks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentChunkDTO> getBySource(String source) {
        log.info("Fetching document chunks for source={}", source);
        List<DocumentChunk> chunks = documentChunkRepository.findBySource(source);
        log.debug("Found {} chunks for source={}", chunks.size(), source);
        return documentChunkMapper.toDTO(chunks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentChunkDTO> getBySourceTypeAndTenantId(SourceType sourceType, String tenantId) {
        log.info("Fetching document chunks sourceType={}, tenantId={}", sourceType, tenantId);
        List<DocumentChunk> chunks = documentChunkRepository.findBySourceTypeAndTenantId(sourceType, tenantId);
        log.debug("Found {} chunks for sourceType={} tenantId={}", chunks.size(), sourceType, tenantId);
        return documentChunkMapper.toDTO(chunks);
    }

    @Override
    @Transactional(readOnly = true)
    public long countBySource(String source) {
        log.info("Counting chunks for source={}", source);
        return documentChunkRepository.countBySource(source);
    }
}
