package com.example.demo.user.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SecurityService {
    private String endpoint1;
    private String endpoint2;
    private String role1;
    private String role2;

    @Value("${security.endpoint1}")
    public void setEndpoint1(String endpoint1) {
        this.endpoint1 = endpoint1;
    }

    @Value("${security.endpoint2}")
    public void setEndpoint2(String endpoint2) {
        this.endpoint2 = endpoint2;
    }

    @Value("${security.role1}")
    public void setRole1(String role1) {
        this.role1 = role1;
    }

    @Value("${security.role2}")
    public void setRole2(String role2) {
        this.role2 = role2;
    }

    public Map<String, List<String>> getEndpointRoles() {
        Map<String, List<String>> endpointRoles = new HashMap<>();
        endpointRoles.put(endpoint1, parseRoles(role1));
        endpointRoles.put(endpoint2, parseRoles(role2));
        return endpointRoles;
    }

    private List<String> parseRoles(String role) {
        return Arrays.asList(role.trim().split("\\s*,\\s*"));
    }
}
