package com.classapp.satagram;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Confi {
    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {


        http.authorizeHttpRequests(
            (authorizeHttpRequests)->{
                authorizeHttpRequests.anyRequest().permitAll();
            }).httpBasic(
                (httpBasic)->{
                    httpBasic.disable();
                }).sessionManagement(
                    (sessionManagement)->{
                        sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
                    }).csrf(
                        (csrf)->{
                            csrf.disable();
                        });

        return http.build();
    }
}
