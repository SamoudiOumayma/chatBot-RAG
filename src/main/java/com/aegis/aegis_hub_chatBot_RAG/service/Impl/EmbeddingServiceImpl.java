package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.service.IEmbeddingService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmbeddingServiceImpl implements IEmbeddingService {

    private final EmbeddingModel embeddingModel;
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public float[] generateEmbedding(String text) {
        String key = "emb:" + DigestUtils.sha256Hex(text);

        String cached = redisTemplate.opsForValue().get(key);
        if (cached != null) {
            log.debug("Cache hit embedding");
            try {
                return objectMapper.readValue(cached, float[].class);
            } catch (JsonProcessingException e) {
                log.warn("Deserialization error for cached embedding, regenerating: {}", e.getMessage());
            }
        }

        EmbeddingResponse response = embeddingModel.embedForResponse(List.of(text));
        float[] result = response.getResults().get(0).getOutput();

        try {
            redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(result), Duration.ofSeconds(86400));
        } catch (JsonProcessingException e) {
            log.warn("Failed to cache embedding: {}", e.getMessage());
        }

        log.info("Embedding généré via Gemini, {} dims", result.length);
        return result;
    }
}
