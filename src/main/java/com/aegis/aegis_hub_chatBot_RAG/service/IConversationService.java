package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.service.dto.ConversationDTO;

import java.util.List;
import java.util.UUID;

public interface IConversationService {

    ConversationDTO create(ConversationDTO dto);

    ConversationDTO update(UUID id, ConversationDTO dto);

    ConversationDTO getById(UUID id);

    List<ConversationDTO> getAll();

    void delete(UUID id);

    List<ConversationDTO> getByUserId(String userId);

    List<ConversationDTO> getByTenantId(String tenantId);

    List<ConversationDTO> getByUserIdAndTenantId(String userId, String tenantId);
}
