package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatMessage;
import com.aegis.aegis_hub_chatBot_RAG.domain.Conversation;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import com.aegis.aegis_hub_chatBot_RAG.exception.ResourceNotFoundException;
import com.aegis.aegis_hub_chatBot_RAG.mapper.ChatMessageMapper;
import com.aegis.aegis_hub_chatBot_RAG.repository.IChatMessageRepository;
import com.aegis.aegis_hub_chatBot_RAG.repository.IConversationRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IChatMessageService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatMessageDTO;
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
public class ChatMessageServiceImpl implements IChatMessageService {

    private final IChatMessageRepository chatMessageRepository;
    private final IConversationRepository conversationRepository;
    private final ChatMessageMapper chatMessageMapper;

    @Override
    public ChatMessageDTO create(ChatMessageDTO dto) {
        log.info("Creating chat message in conversationId={}, role={}", dto.getConversationId(), dto.getRole());
        Conversation conversation = conversationRepository.findById(dto.getConversationId())
                .orElseThrow(() -> new ResourceNotFoundException("Conversation", dto.getConversationId()));
        ChatMessage message = chatMessageMapper.toEntity(dto);
        message.setConversation(conversation);
        ChatMessage saved = chatMessageRepository.save(message);
        log.debug("ChatMessage created with id={}", saved.getId());
        return chatMessageMapper.toDTO(saved);
    }

    @Override
    public ChatMessageDTO update(UUID id, ChatMessageDTO dto) {
        log.info("Updating chat message id={}", id);
        ChatMessage existing = chatMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatMessage", id));
        existing.setContent(dto.getContent());
        existing.setRole(dto.getRole());
        existing.setTokensUsed(dto.getTokensUsed());
        ChatMessage updated = chatMessageRepository.save(existing);
        log.debug("ChatMessage id={} updated", id);
        return chatMessageMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public ChatMessageDTO getById(UUID id) {
        log.info("Fetching chat message id={}", id);
        ChatMessage message = chatMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatMessage", id));
        return chatMessageMapper.toDTO(message);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDTO> getAll() {
        log.info("Fetching all chat messages");
        List<ChatMessage> messages = chatMessageRepository.findAll();
        log.debug("Found {} chat messages", messages.size());
        return chatMessageMapper.toDTO(messages);
    }

    @Override
    public void delete(UUID id) {
        log.info("Soft-deleting chat message id={}", id);
        chatMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ChatMessage", id));
        chatMessageRepository.delete(id);
        log.debug("ChatMessage id={} soft-deleted", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDTO> getByConversationId(UUID conversationId) {
        log.info("Fetching messages for conversationId={}", conversationId);
        List<ChatMessage> messages = chatMessageRepository.findByConversationId(conversationId);
        log.debug("Found {} messages for conversationId={}", messages.size(), conversationId);
        return chatMessageMapper.toDTO(messages);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDTO> getByConversationIdAndRole(UUID conversationId, Role role) {
        log.info("Fetching messages for conversationId={}, role={}", conversationId, role);
        List<ChatMessage> messages = chatMessageRepository.findByConversationIdAndRole(conversationId, role);
        log.debug("Found {} messages for conversationId={} role={}", messages.size(), conversationId, role);
        return chatMessageMapper.toDTO(messages);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer sumTokensByConversationId(UUID conversationId) {
        log.info("Summing tokens for conversationId={}", conversationId);
        Integer total = chatMessageRepository.sumTokensByConversationId(conversationId);
        log.debug("Total tokens for conversationId={}: {}", conversationId, total);
        return total;
    }
}
