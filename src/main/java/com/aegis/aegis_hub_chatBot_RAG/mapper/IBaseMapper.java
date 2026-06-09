package com.aegis.aegis_hub_chatBot_RAG.mapper;

import java.util.List;
import java.util.Set;

public interface IBaseMapper<E, D> {

  D toDTO(E entity);

  E toEntity(D dto);

  List<D> toDTO(List<E> entities);

  List<E> toEntity(List<D> dtos);

  Set<D> toDTO(Set<E> entities);

  Set<E> toEntity(Set<D> dtos);


}
