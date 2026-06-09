package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.Conversation;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ConversationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ChatMessageMapper.class})
public interface ConversationMapper extends IBaseMapper<Conversation, ConversationDTO> {

}
