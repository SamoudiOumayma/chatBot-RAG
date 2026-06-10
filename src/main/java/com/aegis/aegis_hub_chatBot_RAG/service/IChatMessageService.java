package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatMessageDTO;

import java.util.List;
import java.util.UUID;

public interface IChatMessageService {

    ChatMessageDTO create(ChatMessageDTO dto);

    ChatMessageDTO update(UUID id, ChatMessageDTO dto);

    ChatMessageDTO getById(UUID id);

    List<ChatMessageDTO> getAll();

    void delete(UUID id);

    List<ChatMessageDTO> getByConversationId(UUID conversationId);

    List<ChatMessageDTO> getByConversationIdAndRole(UUID conversationId, Role role);

    Integer sumTokensByConversationId(UUID conversationId);
}
