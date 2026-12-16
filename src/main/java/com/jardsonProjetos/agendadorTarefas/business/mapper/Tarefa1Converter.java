package com.jardsonProjetos.agendadorTarefas.business.mapper;

import com.jardsonProjetos.agendadorTarefas.business.dto.Tarefa1DTO;
import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface Tarefa1Converter {

    Tarefa1Entity paraTarefas1Entity(Tarefa1DTO dto);

    Tarefa1DTO paraTarefa1DTO(Tarefa1Entity entity);
}
