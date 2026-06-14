package com.aegis.aegis_hub_chatBot_RAG.repository;

import com.aegis.aegis_hub_chatBot_RAG.domain.IndexationJob;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.JobStatus;
import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IIndexationJobRepository extends IBaseRepository<IndexationJob, UUID> {

    @Query("SELECT j FROM IndexationJob j WHERE j.status = :status ORDER BY j.createdAt DESC")
    List<IndexationJob> findByStatus(@Param("status") JobStatus status);

    @Query("SELECT j FROM IndexationJob j WHERE j.tenantId = :tenantId ORDER BY j.createdAt DESC")
    List<IndexationJob> findByTenantId(@Param("tenantId") String tenantId);

    @Query("SELECT j FROM IndexationJob j WHERE j.sourceType = :sourceType ORDER BY j.createdAt DESC")
    List<IndexationJob> findBySourceType(@Param("sourceType") SourceType sourceType);

    @Query("SELECT j FROM IndexationJob j WHERE j.tenantId = :tenantId AND j.status = :status ORDER BY j.createdAt DESC")
    List<IndexationJob> findByTenantIdAndStatus(@Param("tenantId") String tenantId, @Param("status") JobStatus status);

    @Query("SELECT j FROM IndexationJob j WHERE j.status IN ('PENDING', 'RUNNING') ORDER BY j.createdAt ASC")
    List<IndexationJob> findActiveJobs();

    @Query("SELECT j FROM IndexationJob j WHERE j.sourceType = :sourceType AND j.tenantId = :tenantId AND j.status = 'SUCCESS' ORDER BY j.createdAt DESC")
    Optional<IndexationJob> findLastSuccessfulJob(@Param("sourceType") SourceType sourceType, @Param("tenantId") String tenantId);

    @Query("SELECT j FROM IndexationJob j WHERE j.sourceType = :sourceType ORDER BY j.createdAt DESC LIMIT 1")
    Optional<IndexationJob> findTopBySourceTypeOrderByCreatedAtDesc(@Param("sourceType") SourceType sourceType);
}
