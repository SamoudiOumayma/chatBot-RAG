package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.ChatSuggestion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IChatSuggestionRepository extends IBaseRepository<ChatSuggestion, UUID> {

    @Query("SELECT s FROM ChatSuggestion s WHERE (s.tenantId = :tenantId OR s.tenantId IS NULL) AND s.active = true AND s.deleted = false ORDER BY s.displayOrder ASC")
    List<ChatSuggestion> findActiveByTenantId(@Param("tenantId") String tenantId);

    @Query("SELECT s FROM ChatSuggestion s WHERE s.tenantId IS NULL AND s.active = true AND s.deleted = false ORDER BY s.displayOrder ASC")
    List<ChatSuggestion> findGlobalActive();

    @Query("SELECT s FROM ChatSuggestion s WHERE s.category = :category AND s.active = true AND s.deleted = false ORDER BY s.displayOrder ASC")
    List<ChatSuggestion> findByCategory(@Param("category") String category);

    @Query("SELECT s FROM ChatSuggestion s WHERE s.tenantId = :tenantId AND s.deleted = false ORDER BY s.displayOrder ASC")
    List<ChatSuggestion> findByTenantId(@Param("tenantId") String tenantId);
}
