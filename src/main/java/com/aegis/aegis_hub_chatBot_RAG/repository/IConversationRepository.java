package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.Conversation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IConversationRepository extends IBaseRepository<Conversation, UUID> {

    @Query("SELECT c FROM Conversation c WHERE c.userId = :userId AND c.deleted = false ORDER BY c.updatedAt DESC")
    List<Conversation> findByUserId(@Param("userId") String userId);

    @Query("SELECT c FROM Conversation c WHERE c.tenantId = :tenantId AND c.deleted = false ORDER BY c.updatedAt DESC")
    List<Conversation> findByTenantId(@Param("tenantId") String tenantId);

    @Query("SELECT c FROM Conversation c WHERE c.userId = :userId AND c.tenantId = :tenantId AND c.deleted = false ORDER BY c.updatedAt DESC")
    List<Conversation> findByUserIdAndTenantId(@Param("userId") String userId, @Param("tenantId") String tenantId);
}
