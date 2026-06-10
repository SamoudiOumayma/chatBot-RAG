package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import com.aegis.aegis_hub_chatBot_RAG.service.IAuditLogService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.AuditLogDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final IAuditLogService auditLogService;

    @PostMapping
    public ResponseEntity<AuditLogDTO> create(@RequestBody AuditLogDTO dto) {
        log.info("POST /api/audit-logs");
        return ResponseEntity.status(HttpStatus.CREATED).body(auditLogService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLogDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/audit-logs/{}", id);
        return ResponseEntity.ok(auditLogService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<AuditLogDTO>> getAll() {
        log.info("GET /api/audit-logs");
        return ResponseEntity.ok(auditLogService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/audit-logs/{}", id);
        auditLogService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogDTO>> getByUserId(@PathVariable String userId) {
        log.info("GET /api/audit-logs/user/{}", userId);
        return ResponseEntity.ok(auditLogService.getByUserId(userId));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<AuditLogDTO>> getByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/audit-logs/tenant/{}", tenantId);
        return ResponseEntity.ok(auditLogService.getByTenantId(tenantId));
    }

    @GetMapping("/tenant/{tenantId}/provider/{provider}")
    public ResponseEntity<List<AuditLogDTO>> getByTenantIdAndProvider(
            @PathVariable String tenantId,
            @PathVariable LlmProvider provider) {
        log.info("GET /api/audit-logs/tenant/{}/provider/{}", tenantId, provider);
        return ResponseEntity.ok(auditLogService.getByTenantIdAndProvider(tenantId, provider));
    }

    @GetMapping("/tenant/{tenantId}/period")
    public ResponseEntity<List<AuditLogDTO>> getByPeriod(
            @PathVariable String tenantId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        log.info("GET /api/audit-logs/tenant/{}/period?from={}&to={}", tenantId, from, to);
        return ResponseEntity.ok(auditLogService.getByTenantIdAndTimestampBetween(tenantId, from, to));
    }
}
