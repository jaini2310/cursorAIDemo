package com.example.demo.config;

import com.example.demo.jwt.JwtRequestFilter;
import com.example.demo.user.service.SecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    private final SecurityService securityService;

    @Autowired
    @Lazy
    private CustomAuthenticationProvider customAuthenticationProvider;

    public SecurityConfig(@Autowired SecurityService securityService) {
        this.securityService = securityService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> {
            auth.requestMatchers("/", "/register", "/login", "/register/save").permitAll();
            securityService.getEndpointRoles().forEach((endpoint, role) -> {
                if (role.size() == 1) {
                    auth.requestMatchers(endpoint).hasRole(role.get(0));
                } else {
                    auth.requestMatchers(endpoint).hasAnyRole(role.toArray(new String[0]));
                }
            });
            auth.anyRequest().authenticated();
        }).sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(customAuthenticationProvider).addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}