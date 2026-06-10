package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatSuggestionDTO;

import java.util.List;
import java.util.UUID;

public interface IChatSuggestionService {

    ChatSuggestionDTO create(ChatSuggestionDTO dto);

    ChatSuggestionDTO update(UUID id, ChatSuggestionDTO dto);

    ChatSuggestionDTO getById(UUID id);

    List<ChatSuggestionDTO> getAll();

    void delete(UUID id);

    List<ChatSuggestionDTO> getActiveByTenantId(String tenantId);

    List<ChatSuggestionDTO> getGlobalActive();

    List<ChatSuggestionDTO> getByCategory(String category);

    List<ChatSuggestionDTO> getByTenantId(String tenantId);
}
