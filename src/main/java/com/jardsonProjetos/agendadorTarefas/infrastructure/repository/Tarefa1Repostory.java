package com.jardsonProjetos.agendadorTarefas.infrastructure.repository;

import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface Tarefa1Repostory extends MongoRepository<Tarefa1Entity, String> {

    List<Tarefa1Entity> findByDataEventoBetween(LocalDateTime dataInicial, LocalDateTime dataFinal);

    List<Tarefa1Entity> findByEmailUsuario(String email);
}
