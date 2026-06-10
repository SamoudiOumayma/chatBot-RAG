package com.aegis.aegis_hub_chatBot_RAG.web;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import com.aegis.aegis_hub_chatBot_RAG.service.IChatMessageService;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.ChatMessageDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class ChatMessageController {

    private final IChatMessageService chatMessageService;

    @PostMapping
    public ResponseEntity<ChatMessageDTO> create(@RequestBody ChatMessageDTO dto) {
        log.info("POST /api/messages");
        return ResponseEntity.status(HttpStatus.CREATED).body(chatMessageService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChatMessageDTO> update(@PathVariable UUID id, @RequestBody ChatMessageDTO dto) {
        log.info("PUT /api/messages/{}", id);
        return ResponseEntity.ok(chatMessageService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatMessageDTO> getById(@PathVariable UUID id) {
        log.info("GET /api/messages/{}", id);
        return ResponseEntity.ok(chatMessageService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ChatMessageDTO>> getAll() {
        log.info("GET /api/messages");
        return ResponseEntity.ok(chatMessageService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("DELETE /api/messages/{}", id);
        chatMessageService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<List<ChatMessageDTO>> getByConversationId(@PathVariable UUID conversationId) {
        log.info("GET /api/messages/conversation/{}", conversationId);
        return ResponseEntity.ok(chatMessageService.getByConversationId(conversationId));
    }

    @GetMapping("/conversation/{conversationId}/role/{role}")
    public ResponseEntity<List<ChatMessageDTO>> getByConversationIdAndRole(
            @PathVariable UUID conversationId,
            @PathVariable Role role) {
        log.info("GET /api/messages/conversation/{}/role/{}", conversationId, role);
        return ResponseEntity.ok(chatMessageService.getByConversationIdAndRole(conversationId, role));
    }

    @GetMapping("/conversation/{conversationId}/tokens")
    public ResponseEntity<Integer> sumTokens(@PathVariable UUID conversationId) {
        log.info("GET /api/messages/conversation/{}/tokens", conversationId);
        return ResponseEntity.ok(chatMessageService.sumTokensByConversationId(conversationId));
    }
}
