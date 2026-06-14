package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.service.IChunkingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ChunkingServiceImpl implements IChunkingService {

    @Override
    public List<Document> splitIntoChunks(String text, String source, String tenantId, SourceType sourceType) {
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(500)
                .withMinChunkSizeChars(50)
                .build();

        Document document = new Document(text, Map.of(
                "tenantId",   tenantId,
                "sourceType", sourceType.name(),
                "source",     source
        ));

        List<Document> chunks = splitter.apply(List.of(document));
        log.info("{} chunks générés pour source={}", chunks.size(), source);
        return chunks;
    }
}
