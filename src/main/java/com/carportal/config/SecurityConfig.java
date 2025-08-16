package com.carportal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
public class SecurityConfig {

    private JWTFilter jwtFilter;

    public SecurityConfig(JWTFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http.csrf().disable().cors().disable();

        http.addFilterBefore(jwtFilter, AuthorizationFilter.class);

        //haap
        //http.authorizeHttpRequests().anyRequest().permitAll();

        http.authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/user/sign-up","/api/v1/auth/login","/api/v1/auth/owner/sign-up")
                .permitAll()
                .requestMatchers("/api/v1/car").hasRole("USER")
                .anyRequest()
                .authenticated();

        return  http.build();

    }
}
