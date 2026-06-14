package com.aegis.aegis_hub_chatBot_RAG.service;

public interface IEmbeddingService {

    float[] generateEmbedding(String text);
}
