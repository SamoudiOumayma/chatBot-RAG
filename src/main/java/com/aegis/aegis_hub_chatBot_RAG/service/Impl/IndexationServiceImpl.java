package com.aegis.aegis_hub_chatBot_RAG.service.Impl;

import com.aegis.aegis_hub_chatBot_RAG.domain.IndexationJob;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.repository.IIndexationJobRepository;
import com.aegis.aegis_hub_chatBot_RAG.service.IChunkingService;
import com.aegis.aegis_hub_chatBot_RAG.service.IIndexationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class IndexationServiceImpl implements IIndexationService {

    private final VectorStore vectorStore;
    private final IChunkingService chunkingService;
    private final IIndexationJobRepository jobRepository;

    @Async
    @Override
    public void indexDocumentation(String content, String source, String tenantId) {
        IndexationJob job = jobRepository.save(IndexationJob.builder()
                .status(JobStatus.PENDING)
                .sourceType(SourceType.DOC)
                .tenantId(tenantId)
                .build());

        job.markRunning();

        try {
            List<Document> chunks = chunkingService.splitIntoChunks(content, source, tenantId, SourceType.DOC);
            vectorStore.add(chunks);
            job.markSuccess(chunks.size());
            log.info("Indexation DOC terminée : {} chunks pour tenant={}", chunks.size(), tenantId);
        } catch (Exception e) {
            job.markFailed(e.getMessage());
            log.error("Indexation DOC échouée : {}", e.getMessage());
        } finally {
            jobRepository.save(job);
        }
    }

    @Async
    @Override
    public void indexBusinessData(String tenantId) {
        String content = "Produit: Doliprane 500mg, EAN: 3400935349057, Promotion: -10%, Stock: disponible";
        String source  = "business-data-" + tenantId;

        IndexationJob job = jobRepository.save(IndexationJob.builder()
                .status(JobStatus.PENDING)
                .sourceType(SourceType.PRODUCT)
                .tenantId(tenantId)
                .build());

        job.markRunning();

        try {
            List<Document> chunks = chunkingService.splitIntoChunks(content, source, tenantId, SourceType.PRODUCT);
            vectorStore.add(chunks);
            job.markSuccess(chunks.size());
            log.info("Indexation PRODUCT terminée pour tenant={}", tenantId);
        } catch (Exception e) {
            job.markFailed(e.getMessage());
            log.error("Indexation PRODUCT échouée : {}", e.getMessage());
        } finally {
            jobRepository.save(job);
        }
    }
}
