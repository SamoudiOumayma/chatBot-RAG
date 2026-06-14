package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatMessage;
import com.aegis.aegis_hub_chatBot_RAG.domain.Conversation;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatMessageDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface ChatMessageMapper extends IBaseMapper<ChatMessage, ChatMessageDTO> {

    @Override
    @Mapping(source = "conversation.id", target = "conversationId")
    ChatMessageDTO toDTO(ChatMessage entity);

    @Override
    // @Builder de Lombok n'inclut pas les champs hérités de BaseEntity (id),
    // on contourne via new + setId() plutôt que le builder.
    @Mapping(target = "conversation", expression = "java(buildConversation(dto.getConversationId()))")
    ChatMessage toEntity(ChatMessageDTO dto);

    default Conversation buildConversation(UUID conversationId) {
        if (conversationId == null) return null;
        Conversation c = new Conversation();
        c.setId(conversationId);
        return c;
    }
}
