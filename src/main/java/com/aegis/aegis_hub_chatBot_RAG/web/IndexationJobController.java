package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import com.aegis.aegis_hub_chatBot_RAG.service.IIndexationJobService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.IndexationJobDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/indexation-jobs")
@RequiredArgsConstructor
public class IndexationJobController {

    private final IIndexationJobService indexationJobService;

    @PostMapping
    public ResponseEntity<IndexationJobDTO> create(@RequestBody IndexationJobDTO dto) {
        log.info("POST /api/indexation-jobs");
        return ResponseEntity.status(HttpStatus.CREATED).body(indexationJobService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IndexationJobDTO> update(@PathVariable UUID id, @RequestBody IndexationJobDTO dto) {
        log.info("PUT /api/indexation-jobs/{}", id);
        return ResponseEntity.ok(indexationJobService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IndexationJobDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/indexation-jobs/{}", id);
        return ResponseEntity.ok(indexationJobService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<IndexationJobDTO>> getAll() {
        log.info("GET /api/indexation-jobs");
        return ResponseEntity.ok(indexationJobService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/indexation-jobs/{}", id);
        indexationJobService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<IndexationJobDTO>> getByStatus(@PathVariable JobStatus status) {
        log.info("GET /api/indexation-jobs/status/{}", status);
        return ResponseEntity.ok(indexationJobService.getByStatus(status));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<IndexationJobDTO>> getByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/indexation-jobs/tenant/{}", tenantId);
        return ResponseEntity.ok(indexationJobService.getByTenantId(tenantId));
    }

    @GetMapping("/source/{sourceType}")
    public ResponseEntity<List<IndexationJobDTO>> getBySourceType(@PathVariable SourceType sourceType) {
        log.info("GET /api/indexation-jobs/source/{}", sourceType);
        return ResponseEntity.ok(indexationJobService.getBySourceType(sourceType));
    }

    @GetMapping("/tenant/{tenantId}/status/{status}")
    public ResponseEntity<List<IndexationJobDTO>> getByTenantIdAndStatus(
            @PathVariable String tenantId,
            @PathVariable JobStatus status) {
        log.info("GET /api/indexation-jobs/tenant/{}/status/{}", tenantId, status);
        return ResponseEntity.ok(indexationJobService.getByTenantIdAndStatus(tenantId, status));
    }

    @GetMapping("/active")
    public ResponseEntity<List<IndexationJobDTO>> getActiveJobs() {
        log.info("GET /api/indexation-jobs/active");
        return ResponseEntity.ok(indexationJobService.getActiveJobs());
    }

    @GetMapping("/last-successful")
    public ResponseEntity<IndexationJobDTO> getLastSuccessfulJob(
            @RequestParam SourceType sourceType,
            @RequestParam String tenantId) {
        log.info("GET /api/indexation-jobs/last-successful?sourceType={}&tenantId={}", sourceType, tenantId);
        return indexationJobService.findLastSuccessfulJob(sourceType, tenantId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
