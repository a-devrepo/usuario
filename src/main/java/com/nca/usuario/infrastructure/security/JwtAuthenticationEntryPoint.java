package com.nca.usuario.infrastructure.security;

import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (authException.getCause() instanceof SignatureException) {
            response.getWriter().write(
                    "{\"code\":\"TOKEN_INVALID_SIGNATURE\",\"message\":\"Token JWT inválido: assinatura não confere.\"}");
            return;
        }

        response.getWriter().write("{\"code\":\"UNAUTHORIZED\",\"message\":\"Não autorizado.\"}");
    }
}
