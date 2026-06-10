package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.service.IConversationService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ConversationDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final IConversationService conversationService;

    @PostMapping
    public ResponseEntity<ConversationDTO> create(@RequestBody ConversationDTO dto) {
        log.info("POST /api/conversations");
        ConversationDTO created = conversationService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConversationDTO> update(@PathVariable UUID id, @RequestBody ConversationDTO dto) {
        log.info("PUT /api/conversations/{}", id);
        return ResponseEntity.ok(conversationService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConversationDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/conversations/{}", id);
        return ResponseEntity.ok(conversationService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ConversationDTO>> getAll() {
        log.info("GET /api/conversations");
        return ResponseEntity.ok(conversationService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/conversations/{}", id);
        conversationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ConversationDTO>> getByUserId(@PathVariable String userId) {
        log.info("GET /api/conversations/user/{}", userId);
        return ResponseEntity.ok(conversationService.getByUserId(userId));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<ConversationDTO>> getByTenantId(@PathVariable String tenantId) {
        log.info("GET /api/conversations/tenant/{}", tenantId);
        return ResponseEntity.ok(conversationService.getByTenantId(tenantId));
    }

    @GetMapping("/user/{userId}/tenant/{tenantId}")
    public ResponseEntity<List<ConversationDTO>> getByUserIdAndTenantId(
            @PathVariable String userId,
            @PathVariable String tenantId) {
        log.info("GET /api/conversations/user/{}/tenant/{}", userId, tenantId);
        return ResponseEntity.ok(conversationService.getByUserIdAndTenantId(userId, tenantId));
    }
}
