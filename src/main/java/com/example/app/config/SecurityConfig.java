package com.example.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Habilita a configuração de CORS definida no WebConfig
            .cors(withDefaults())
            // Desabilita o CSRF, comum para APIs stateless
            .csrf(AbstractHttpConfigurer::disable)
            // Configura as regras de autorização
            .authorizeHttpRequests(authorize -> authorize
                // Permite requisições OPTIONS para a checagem de pre-flight do CORS
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                // Permite o acesso a rotas internas do ambiente de desenvolvimento
                .requestMatchers("/_workstation/**").permitAll()
                // Permite o acesso público a todos os endpoints da API
                .requestMatchers("/api/**").permitAll()
                // Exige autenticação para qualquer outra requisição (opcional, mas boa prática)
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
