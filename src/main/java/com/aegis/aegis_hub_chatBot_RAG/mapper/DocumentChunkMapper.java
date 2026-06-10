package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.DocumentChunk;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.DocumentChunkDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentChunkMapper extends IBaseMapper<DocumentChunk, DocumentChunkDTO> {
}
