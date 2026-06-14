package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.DocumentChunk;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IDocumentChunkRepository extends IBaseRepository<DocumentChunk, UUID> {

    @Query("SELECT d FROM DocumentChunk d WHERE d.tenantId = :tenantId AND d.deleted = false ORDER BY d.createdAt DESC")
    List<DocumentChunk> findByTenantId(@Param("tenantId") String tenantId);

    @Query("SELECT d FROM DocumentChunk d WHERE d.sourceType = :sourceType AND d.deleted = false ORDER BY d.createdAt DESC")
    List<DocumentChunk> findBySourceType(@Param("sourceType") SourceType sourceType);

    @Query("SELECT d FROM DocumentChunk d WHERE d.source = :source AND d.deleted = false ORDER BY d.createdAt DESC")
    List<DocumentChunk> findBySource(@Param("source") String source);

    @Query("SELECT d FROM DocumentChunk d WHERE d.sourceType = :sourceType AND (d.tenantId = :tenantId OR d.tenantId IS NULL) AND d.deleted = false ORDER BY d.createdAt DESC")
    List<DocumentChunk> findBySourceTypeAndTenantId(@Param("sourceType") SourceType sourceType, @Param("tenantId") String tenantId);

    @Modifying
    @Query("UPDATE DocumentChunk d SET d.deleted = true WHERE d.source = :source AND d.deleted = false")
    void deleteBySource(@Param("source") String source);

    @Query("SELECT COUNT(d) FROM DocumentChunk d WHERE d.source = :source AND d.deleted = false")
    long countBySource(@Param("source") String source);

    @Query("SELECT d FROM DocumentChunk d WHERE (d.tenantId = :tenantId OR d.tenantId IS NULL) AND d.deleted = false ORDER BY d.createdAt DESC")
    List<DocumentChunk> findByTenantIdOrTenantIdIsNull(@Param("tenantId") String tenantId);

    @Modifying
    @Query("UPDATE DocumentChunk d SET d.deleted = true WHERE d.sourceType = :sourceType AND d.tenantId = :tenantId AND d.deleted = false")
    void deleteBySourceTypeAndTenantId(@Param("sourceType") SourceType sourceType, @Param("tenantId") String tenantId);
}
