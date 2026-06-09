package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatMessage;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.Role;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IChatMessageRepository extends IBaseRepository<ChatMessage, UUID> {

    @Query("SELECT m FROM ChatMessage m WHERE m.conversation.id = :conversationId ORDER BY m.createdAt ASC")
    List<ChatMessage> findByConversationId(@Param("conversationId") UUID conversationId);

    @Query("SELECT m FROM ChatMessage m WHERE m.conversation.id = :conversationId AND m.role = :role ORDER BY m.createdAt ASC")
    List<ChatMessage> findByConversationIdAndRole(@Param("conversationId") UUID conversationId, @Param("role") Role role);

    @Query("SELECT COALESCE(SUM(m.tokensUsed), 0) FROM ChatMessage m WHERE m.conversation.id = :conversationId")
    Integer sumTokensByConversationId(@Param("conversationId") UUID conversationId);
}
