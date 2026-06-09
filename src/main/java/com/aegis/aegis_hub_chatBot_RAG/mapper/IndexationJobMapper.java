package com.aegis.aegis_hub_chatBot_RAG.mapper;

import com.aegis.aegis_hub_chatBot_RAG.domain.IndexationJob;
import com.aegis.aegis_hub_chatBot_RAG.service.dto.IndexationJobDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IndexationJobMapper extends IBaseMapper<IndexationJob, IndexationJobDTO> {

}
