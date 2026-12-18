package com.jardsonProjetos.agendadorTarefas.business.mapper;

import com.jardsonProjetos.agendadorTarefas.business.dto.Tarefa1DTO;
import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TarefaUpdateConverter {

    void updateTarefas(Tarefa1DTO dto, @MappingTarget Tarefa1Entity entity);
}
