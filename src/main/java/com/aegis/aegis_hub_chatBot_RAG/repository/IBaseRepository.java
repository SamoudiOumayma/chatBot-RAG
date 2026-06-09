package com.aegis.aegis_hub_chatBot_RAG.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface IBaseRepository<E, ID extends Serializable> extends JpaRepository<E, ID> {

  @Modifying
  @Query("UPDATE #{#entityName} e SET e.deleted = true, e.updatedAt = CURRENT_TIMESTAMP WHERE e.id = :id")
  void delete(@Param("id") ID id);

  @Query("SELECT e FROM #{#entityName} e")
  List<E> findAll();

  @Query("SELECT e FROM #{#entityName} e WHERE e.id = :id")
  Optional<E> findById(@Param("id") ID id);
}
