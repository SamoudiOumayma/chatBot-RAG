package com.aegis.aegis_hub_chatBot_RAG.service;

public interface IIndexationService {

    void indexDocumentation(String content, String source, String tenantId);

    void indexBusinessData(String tenantId);
}
