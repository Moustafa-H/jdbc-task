package org.example.jdbctask.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

//@Component
public class HeaderFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("x-validation-report");

        if (!Objects.equals(header, "true")) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("missing x-validation-report in header");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
