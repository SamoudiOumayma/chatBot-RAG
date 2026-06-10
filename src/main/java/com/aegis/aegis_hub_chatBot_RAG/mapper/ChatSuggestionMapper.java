package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatSuggestion;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatSuggestionDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChatSuggestionMapper extends IBaseMapper<ChatSuggestion, ChatSuggestionDTO> {
}
