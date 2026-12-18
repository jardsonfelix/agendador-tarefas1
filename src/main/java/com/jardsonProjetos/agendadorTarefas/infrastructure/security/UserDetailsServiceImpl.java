package com.jardsonProjetos.agendadorTarefas.infrastructure.security;


import com.jardsonProjetos.agendadorTarefas.business.dto.Usuario1DTO;
import com.jardsonProjetos.agendadorTarefas.infrastructure.client.Usuario1Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    @Autowired
    private Usuario1Client usuario1Client;

    public UserDetails carregaDadosUsuarios(String email, String token){
        Usuario1DTO dto = usuario1Client.buscarUsuarioPorEmail(email, token);

        return User
                .withUsername(dto.getEmail()) // Define o nome de usuário como o e-mail
                .password(dto.getSenha()) // Define a senha do usuário
                .build();
    }
}
