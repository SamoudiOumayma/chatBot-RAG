package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatMessage;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatMessageDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChatMessageMapper extends IBaseMapper<ChatMessage, ChatMessageDTO> {

    @Override
    @Mapping(source = "conversation.id", target = "conversationId")
    ChatMessageDTO toDTO(ChatMessage entity);

    @Override
    @Mapping(source = "conversationId", target = "conversation.id")
    ChatMessage toEntity(ChatMessageDTO dto);
}
