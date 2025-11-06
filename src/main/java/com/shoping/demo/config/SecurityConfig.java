package com.shoping.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // CSRF himoyasini o‘chir
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // 🔓 hamma endpoint ochiq
                )
                .httpBasic(httpBasic -> httpBasic.disable()) // login formni o‘chir
                .formLogin(form -> form.disable()); // form-based auth yo‘q

        return http.build();
    }
}
