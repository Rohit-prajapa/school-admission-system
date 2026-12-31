package com.example.demo.api;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class TenantHeaderFilter extends OncePerRequestFilter {
    public static final String HEADER_NAME = "X-Institution-Id";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String raw = request.getHeader(HEADER_NAME);
        try {
            if (raw != null && !raw.isBlank()) {
                TenantContext.setInstitutionId(Long.parseLong(raw.trim()));
            }
            filterChain.doFilter(request, response);
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid X-Institution-Id header");
        } finally {
            TenantContext.clear();
        }
    }
}
