package com.jardsonProjetos.agendadorTarefas.infrastructure.repository;

import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Tarefa1Repostory extends MongoRepository<Tarefa1Entity, String> {
}
