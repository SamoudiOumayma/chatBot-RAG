package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatSuggestion;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.ChatSuggestionMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IChatSuggestionRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IChatSuggestionService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatSuggestionDTO;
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
public class ChatSuggestionServiceImpl implements IChatSuggestionService {

    private final IChatSuggestionRepository chatSuggestionRepository;
    private final ChatSuggestionMapper chatSuggestionMapper;

    @Override
    public ChatSuggestionDTO create(ChatSuggestionDTO dto) {
        log.info("Creating chat suggestion category={}, tenantId={}", dto.getCategory(), dto.getTenantId());
        ChatSuggestion suggestion = chatSuggestionMapper.toEntity(dto);
        ChatSuggestion saved = chatSuggestionRepository.save(suggestion);
        log.debug("ChatSuggestion created with id={}", saved.getId());
        return chatSuggestionMapper.toDTO(saved);
    }

    @Override
    public ChatSuggestionDTO update(UUID id, ChatSuggestionDTO dto) {
        log.info("Updating chat suggestion id={}", id);
        ChatSuggestion existing = chatSuggestionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatSuggestion", id));
        existing.setQuestion(dto.getQuestion());
        existing.setCategory(dto.getCategory());
        existing.setTenantId(dto.getTenantId());
        existing.setDisplayOrder(dto.getDisplayOrder());
        existing.setActive(dto.isActive());
        ChatSuggestion updated = chatSuggestionRepository.save(existing);
        log.debug("ChatSuggestion id={} updated", id);
        return chatSuggestionMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public ChatSuggestionDTO getById(UUID id) {
        log.info("Fetching chat suggestion id={}", id);
        ChatSuggestion suggestion = chatSuggestionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatSuggestion", id));
        return chatSuggestionMapper.toDTO(suggestion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatSuggestionDTO> getAll() {
        log.info("Fetching all chat suggestions");
        List<ChatSuggestion> suggestions = chatSuggestionRepository.findAll();
        log.debug("Found {} chat suggestions", suggestions.size());
        return chatSuggestionMapper.toDTO(suggestions);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting chat suggestion id={}", id);
        chatSuggestionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatSuggestion", id));
        chatSuggestionRepository.delete(id);
        log.debug("ChatSuggestion id={} soft-deleted", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatSuggestionDTO> getActiveByTenantId(String tenantId) {
        log.info("Fetching active suggestions for tenantId={}", tenantId);
        List<ChatSuggestion> suggestions = chatSuggestionRepository.findActiveByTenantId(tenantId);
        log.debug("Found {} active suggestions for tenantId={}", suggestions.size(), tenantId);
        return chatSuggestionMapper.toDTO(suggestions);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatSuggestionDTO> getGlobalActive() {
        log.info("Fetching global active suggestions");
        List<ChatSuggestion> suggestions = chatSuggestionRepository.findGlobalActive();
        log.debug("Found {} global active suggestions", suggestions.size());
        return chatSuggestionMapper.toDTO(suggestions);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatSuggestionDTO> getByCategory(String category) {
        log.info("Fetching suggestions for category={}", category);
        List<ChatSuggestion> suggestions = chatSuggestionRepository.findByCategory(category);
        log.debug("Found {} suggestions for category={}", suggestions.size(), category);
        return chatSuggestionMapper.toDTO(suggestions);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatSuggestionDTO> getByTenantId(String tenantId) {
        log.info("Fetching all suggestions for tenantId={}", tenantId);
        List<ChatSuggestion> suggestions = chatSuggestionRepository.findByTenantId(tenantId);
        log.debug("Found {} suggestions for tenantId={}", suggestions.size(), tenantId);
        return chatSuggestionMapper.toDTO(suggestions);
    }
}
