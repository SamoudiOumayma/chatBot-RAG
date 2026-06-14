package com.aegis.aegis_hub_chatBot_RAG.service;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import org.springframework.ai.document.Document;

import java.util.List;

public interface IChunkingService {

    List<Document> splitIntoChunks(String text, String source, String tenantId, SourceType sourceType);
}
