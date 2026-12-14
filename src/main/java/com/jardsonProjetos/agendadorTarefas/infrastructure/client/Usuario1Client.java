package com.jardsonProjetos.agendadorTarefas.infrastructure.client;

import com.jardsonProjetos.agendadorTarefas.business.dto.Usuario1DTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="usuario", url="${usuario.url}")
public interface Usuario1Client {

    @GetMapping("/usuario")
    Usuario1DTO buscarUsuarioPorEmail(@RequestParam String email,
                                                      @RequestHeader("Authorization") String token);

}
