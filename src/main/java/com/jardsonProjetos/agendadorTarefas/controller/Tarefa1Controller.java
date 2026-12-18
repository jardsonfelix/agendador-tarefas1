package com.jardsonProjetos.agendadorTarefas.controller;

import com.jardsonProjetos.agendadorTarefas.business.Tarefa1Service;
import com.jardsonProjetos.agendadorTarefas.business.dto.Tarefa1DTO;
import com.jardsonProjetos.agendadorTarefas.infrastructure.enums.StatusNotificacaoEnum;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
public class Tarefa1Controller {

    private final Tarefa1Service tarefa1Service;

    @PostMapping
    public ResponseEntity<Tarefa1DTO> gravarTarefas(@RequestBody Tarefa1DTO dto,
                                                    @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(tarefa1Service.gravarTarefa(token, dto));
    }

    @GetMapping
    public ResponseEntity<List<Tarefa1DTO>> buscaTarefaPorEmail(@RequestHeader("Authorization") String token){
        return ResponseEntity.ok(tarefa1Service.buscaTarefasPorEmail(token));
    }

    @GetMapping("/eventos")
    public ResponseEntity<List<Tarefa1DTO>> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)LocalDateTime dataFinal){

        return ResponseEntity.ok(tarefa1Service.buscarTarefasPorPeriodo(dataInicial,dataFinal));
    }

    @DeleteMapping()
    public ResponseEntity<Void> deletaTarefaPorId(@RequestParam String id){
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    public ResponseEntity<Tarefa1DTO> alteraStatusNotificacao(@RequestParam("status") StatusNotificacaoEnum status,
                                                              @RequestParam("id") String id){
        return ResponseEntity.ok(tarefa1Service.alteraStatus(status,id));
    }

    @PutMapping
    public ResponseEntity<Tarefa1DTO> updateTarefas(@RequestBody Tarefa1DTO dto, @RequestParam("id") String id){
        return ResponseEntity.ok(tarefa1Service.updateTarefas(dto, id));
    }

}
