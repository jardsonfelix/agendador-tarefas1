package com.jardsonProjetos.agendadorTarefas.business.mapper;

import com.jardsonProjetos.agendadorTarefas.business.dto.Tarefa1DTO;
import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import org.apache.catalina.LifecycleState;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel="spring")
public interface Tarefa1Converter {

    Tarefa1Entity paraTarefas1Entity(Tarefa1DTO dto);

    Tarefa1DTO paraTarefa1DTO(Tarefa1Entity entity);

    List<Tarefa1Entity> paraListaTarefaEntity(List<Tarefa1DTO> dtos);

    List<Tarefa1DTO> paraListaTarefaDTO(List<Tarefa1Entity> entities);

}
