package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.AuditLog;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.LlmProvider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface IAuditLogRepository extends IBaseRepository<AuditLog, UUID> {

    @Query("SELECT a FROM AuditLog a WHERE a.userId = :userId AND a.deleted = false ORDER BY a.timestamp DESC")
    List<AuditLog> findByUserId(@Param("userId") String userId);

    @Query("SELECT a FROM AuditLog a WHERE a.tenantId = :tenantId AND a.deleted = false ORDER BY a.timestamp DESC")
    List<AuditLog> findByTenantId(@Param("tenantId") String tenantId);

    @Query("SELECT a FROM AuditLog a WHERE a.tenantId = :tenantId AND a.provider = :provider AND a.deleted = false ORDER BY a.timestamp DESC")
    List<AuditLog> findByTenantIdAndProvider(@Param("tenantId") String tenantId, @Param("provider") LlmProvider provider);

    @Query("SELECT a FROM AuditLog a WHERE a.tenantId = :tenantId AND a.timestamp BETWEEN :from AND :to AND a.deleted = false ORDER BY a.timestamp DESC")
    List<AuditLog> findByTenantIdAndTimestampBetween(@Param("tenantId") String tenantId,
                                                      @Param("from") LocalDateTime from,
                                                      @Param("to") LocalDateTime to);

    @Query("SELECT a FROM AuditLog a WHERE a.tenantId = :tenantId AND a.userId = :userId AND a.deleted = false ORDER BY a.timestamp DESC")
    Page<AuditLog> findByTenantIdAndUserId(@Param("tenantId") String tenantId,
                                           @Param("userId") String userId,
                                           Pageable pageable);

    @Modifying
    @Query("UPDATE AuditLog a SET a.deleted = true WHERE a.tenantId = :tenantId AND a.userId = :userId AND a.deleted = false")
    void deleteByTenantIdAndUserId(@Param("tenantId") String tenantId, @Param("userId") String userId);
}
