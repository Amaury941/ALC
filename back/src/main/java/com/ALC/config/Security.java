package com.ALC.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class Security {

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) {
        
        http
        .csrf(crsf-> crsf.disable())
        .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
        .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }

    @Bean
    public org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }

}
/*
# crsf
O CSRF (Cross-Site Request Forgery) em requisições HTTP é uma falha de segurança que força o navegador de um usuário autenticado a enviar uma solicitação HTTP não intencional a um site confiável, executando ações indesejadas sem o conhecimento da vítima.

# sessionManagement
O HTTP stateless significa que o protocolo trata cada requisição como uma transação isolada.

Como criamos estado se o HTTP é stateless?
    Uso de cookies.
    Envio de tokens de acesso (como JWT) a cada chamada.
    Armazenamento de dados no lado do cliente
*/