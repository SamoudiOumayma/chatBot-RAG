package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.service.IDocumentChunkService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.DocumentChunkDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/document-chunks")
@RequiredArgsConstructor
public class DocumentChunkController {

    private final IDocumentChunkService documentChunkService;

    @PostMapping
    public ResponseEntity<DocumentChunkDTO> create(@RequestBody DocumentChunkDTO dto) {
        log.info("POST /api/document-chunks");
        return ResponseEntity.status(HttpStatus.CREATED).body(documentChunkService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentChunkDTO> update(@PathVariable UUID id, @RequestBody DocumentChunkDTO dto) {
        log.info("PUT /api/document-chunks/{}", id);
        return ResponseEntity.ok(documentChunkService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentChunkDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/document-chunks/{}", id);
        return ResponseEntity.ok(documentChunkService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<DocumentChunkDTO>> getAll() {
        log.info("GET /api/document-chunks");
        return ResponseEntity.ok(documentChunkService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/document-chunks/{}", id);
        documentChunkService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/source")
    public ResponseEntity<Void> deleteBySource(@RequestParam String source) {
        log.info("DELETE /api/document-chunks/source?source={}", source);
        documentChunkService.deleteBySource(source);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<DocumentChunkDTO>> getByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/document-chunks/tenant/{}", tenantId);
        return ResponseEntity.ok(documentChunkService.getByTenantId(tenantId));
    }

    @GetMapping("/source-type/{sourceType}")
    public ResponseEntity<List<DocumentChunkDTO>> getBySourceType(@PathVariable SourceType sourceType) {
        log.info("GET /api/document-chunks/source-type/{}", sourceType);
        return ResponseEntity.ok(documentChunkService.getBySourceType(sourceType));
    }

    @GetMapping("/source-type/{sourceType}/tenant/{tenantId}")
    public ResponseEntity<List<DocumentChunkDTO>> getBySourceTypeAndTenantId(
            @PathVariable SourceType sourceType,
            @PathVariable String tenantId) {
        log.info("GET /api/document-chunks/source-type/{}/tenant/{}", sourceType, tenantId);
        return ResponseEntity.ok(documentChunkService.getBySourceTypeAndTenantId(sourceType, tenantId));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countBySource(@RequestParam String source) {
        log.info("GET /api/document-chunks/count?source={}", source);
        return ResponseEntity.ok(documentChunkService.countBySource(source));
    }
}
