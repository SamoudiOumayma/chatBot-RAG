package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.Conversation;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.ConversationMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IConversationRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IConversationService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ConversationDTO;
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
public class ConversationServiceImpl implements IConversationService {

    private final IConversationRepository conversationRepository;
    private final ConversationMapper conversationMapper;

    @Override
    public ConversationDTO create(ConversationDTO dto) {
        log.info("Creating conversation for userId={}, tenantId={}", dto.getUserId(), dto.getTenantId());
        Conversation conversation = conversationMapper.toEntity(dto);
        Conversation saved = conversationRepository.save(conversation);
        log.debug("Conversation created with id={}", saved.getId());
        return conversationMapper.toDTO(saved);
    }

    @Override
    public ConversationDTO update(UUID id, ConversationDTO dto) {
        log.info("Updating conversation id={}", id);
        Conversation existing = conversationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conversation", id));
        existing.setTitle(dto.getTitle());
        Conversation updated = conversationRepository.save(existing);
        log.debug("Conversation id={} updated", id);
        return conversationMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public ConversationDTO getById(UUID id) {
        log.info("Fetching conversation id={}", id);
        Conversation conversation = conversationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conversation", id));
        return conversationMapper.toDTO(conversation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationDTO> getAll() {
        log.info("Fetching all conversations");
        List<Conversation> conversations = conversationRepository.findAll();
        log.debug("Found {} conversations", conversations.size());
        return conversationMapper.toDTO(conversations);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting conversation id={}", id);
        conversationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conversation", id));
        conversationRepository.delete(id);
        log.debug("Conversation id={} soft-deleted", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationDTO> getByUserId(String userId) {
        log.info("Fetching conversations for userId={}", userId);
        List<Conversation> conversations = conversationRepository.findByUserId(userId);
        log.debug("Found {} conversations for userId={}", conversations.size(), userId);
        return conversationMapper.toDTO(conversations);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationDTO> getByTenantId(String tenantId) {
        log.info("Fetching conversations for tenantId={}", tenantId);
        List<Conversation> conversations = conversationRepository.findByTenantId(tenantId);
        log.debug("Found {} conversations for tenantId={}", conversations.size(), tenantId);
        return conversationMapper.toDTO(conversations);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationDTO> getByUserIdAndTenantId(String userId, String tenantId) {
        log.info("Fetching conversations for userId={}, tenantId={}", userId, tenantId);
        List<Conversation> conversations = conversationRepository.findByUserIdAndTenantId(userId, tenantId);
        log.debug("Found {} conversations for userId={} tenantId={}", conversations.size(), userId, tenantId);
        return conversationMapper.toDTO(conversations);
    }
}
