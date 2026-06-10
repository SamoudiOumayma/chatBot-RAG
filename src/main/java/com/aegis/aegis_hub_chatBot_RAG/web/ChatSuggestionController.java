package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.service.IChatSuggestionService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatSuggestionDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/suggestions")
@RequiredArgsConstructor
public class ChatSuggestionController {

    private final IChatSuggestionService chatSuggestionService;

    @PostMapping
    public ResponseEntity<ChatSuggestionDTO> create(@RequestBody ChatSuggestionDTO dto) {
        log.info("POST /api/suggestions");
        return ResponseEntity.status(HttpStatus.CREATED).body(chatSuggestionService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChatSuggestionDTO> update(@PathVariable UUID id, @RequestBody ChatSuggestionDTO dto) {
        log.info("PUT /api/suggestions/{}", id);
        return ResponseEntity.ok(chatSuggestionService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatSuggestionDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/suggestions/{}", id);
        return ResponseEntity.ok(chatSuggestionService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ChatSuggestionDTO>> getAll() {
        log.info("GET /api/suggestions");
        return ResponseEntity.ok(chatSuggestionService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/suggestions/{}", id);
        chatSuggestionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active/tenant/{tenantId}")
    public ResponseEntity<List<ChatSuggestionDTO>> getActiveByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/suggestions/active/tenant/{}", tenantId);
        return ResponseEntity.ok(chatSuggestionService.getActiveByTenantId(tenantId));
    }

    @GetMapping("/active/global")
    public ResponseEntity<List<ChatSuggestionDTO>> getGlobalActive() {
        log.info("GET /api/suggestions/active/global");
        return ResponseEntity.ok(chatSuggestionService.getGlobalActive());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<ChatSuggestionDTO>> getByCategory(@PathVariable String category) {
        log.info("GET /api/suggestions/category/{}", category);
        return ResponseEntity.ok(chatSuggestionService.getByCategory(category));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<ChatSuggestionDTO>> getByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/suggestions/tenant/{}", tenantId);
        return ResponseEntity.ok(chatSuggestionService.getByTenantId(tenantId));
    }
}
