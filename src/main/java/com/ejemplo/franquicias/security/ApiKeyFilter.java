package com.ejemplo.franquicias.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
@Profile("cloud")
public class ApiKeyFilter extends OncePerRequestFilter {

    private final String apiKey;

    public ApiKeyFilter(@Value("${API_KEY}") String apiKey) {
        if (apiKey.isBlank()) {
            throw new IllegalArgumentException("API_KEY es obligatoria");
        }

        this.apiKey = apiKey;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getRequestURI().startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String clave = request.getHeader("X-API-Key");

        if (clave == null || !MessageDigest.isEqual(
                apiKey.getBytes(StandardCharsets.UTF_8),
                clave.getBytes(StandardCharsets.UTF_8))) {

            response.setStatus(401);
            response.setContentType("application/json");
            response.getWriter().write(
                "{\"error\":\"No autorizado\"}"
            );

            return;
        }

        filterChain.doFilter(request, response);
    }
}