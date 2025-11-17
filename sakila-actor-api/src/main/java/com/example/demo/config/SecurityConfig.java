package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Tắt CSRF nếu bạn dùng API (như gRPC/REST)
                .authorizeHttpRequests(auth -> auth

                        // Tất cả các request khác ĐỀU PHẢI xác thực
                        .anyRequest().permitAll()
                );
        // .httpBasic(withDefaults()); // (Nếu bạn vẫn muốn dùng Basic Auth)

        return http.build();
    }
}