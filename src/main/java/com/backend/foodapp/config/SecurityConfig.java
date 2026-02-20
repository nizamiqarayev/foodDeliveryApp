package com.backend.foodapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
         
            .csrf(csrf -> csrf.disable())

          
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/restaurants/**", "/api/menu-items/**", "/api/users/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/restaurants/**", "/menu-items/**").authenticated()
                .requestMatchers(HttpMethod.PUT, "/restaurants/**", "/menu-items/**").authenticated()
                .requestMatchers(HttpMethod.DELETE, "/restaurants/**", "/menu-items/**").authenticated()
           
                .anyRequest().authenticated()
            )


            .httpBasic(httpBasic -> {});

        return http.build();
    }
}
