package com.jardsonProjetos.agendadorTarefas.business;

import com.jardsonProjetos.agendadorTarefas.business.dto.Tarefa1DTO;
import com.jardsonProjetos.agendadorTarefas.business.mapper.Tarefa1Converter;
import com.jardsonProjetos.agendadorTarefas.business.mapper.TarefaUpdateConverter;
import com.jardsonProjetos.agendadorTarefas.infrastructure.entity.Tarefa1Entity;
import com.jardsonProjetos.agendadorTarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.jardsonProjetos.agendadorTarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.jardsonProjetos.agendadorTarefas.infrastructure.repository.Tarefa1Repostory;
import com.jardsonProjetos.agendadorTarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Tarefa1Service {

    private final Tarefa1Repostory tarefa1Repostory;
    private final Tarefa1Converter tarefa1Converter;
    private final TarefaUpdateConverter  tarefa1UpdateConverter;
    private final JwtUtil jwtUtil;


    public Tarefa1DTO gravarTarefa(String token, Tarefa1DTO dto) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));

        dto.setDataCriacao(LocalDateTime.now());
        dto.setEmailUsuario(email);
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);

        Tarefa1Entity entity = tarefa1Converter.paraTarefas1Entity(dto);
        return tarefa1Converter.paraTarefa1DTO(
                tarefa1Repostory.save(entity));
    }

    public List<Tarefa1DTO> buscarTarefasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {
        return tarefa1Converter.paraListaTarefaDTO(
                tarefa1Repostory.findByDataEventoBetween(dataInicial, dataFinal));

    }

    public List<Tarefa1DTO> buscaTarefasPorEmail(String token) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        return tarefa1Converter.paraListaTarefaDTO(tarefa1Repostory.findByEmailUsuario(email));
    }

    public void deletaTarefaPorId(String id) {
        try {
            tarefa1Repostory.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao deletar por id, id inexistente " + id, e.getCause());
        }
    }

    public Tarefa1DTO alteraStatus(StatusNotificacaoEnum status, String id) {
        try {
            Tarefa1Entity entity = tarefa1Repostory.findById(id).orElseThrow(
                    () -> new ResourceNotFoundException("Tarefa não encontrada " + id));
            entity.setStatusNotificacaoEnum(status);
            return tarefa1Converter.paraTarefa1DTO(tarefa1Repostory.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa " + e.getCause());
        }
    }

    public Tarefa1DTO updateTarefas(Tarefa1DTO dto, String id) {
        try {
            Tarefa1Entity entity = tarefa1Repostory.findById(id).orElseThrow(
                    () -> new ResourceNotFoundException("Tarefa não encontrada " + id));
            tarefa1UpdateConverter.updateTarefas(dto, entity);
            return tarefa1Converter.paraTarefa1DTO(tarefa1Repostory.save(entity));

        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa " + e.getCause());
        }

    }
}
