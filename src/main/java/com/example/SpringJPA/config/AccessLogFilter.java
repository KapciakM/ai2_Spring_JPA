package com.example.SpringJPA.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AccessLogFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger("ACCESS");

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        long start = System.currentTimeMillis();
        try {
            chain.doFilter(req, res);
        } finally {
            String query = req.getQueryString() == null ? "" : "?" + req.getQueryString();
            log.info("{} {}{} -> {} ({} ms) ip={} origin={}",
                    req.getMethod(), req.getRequestURI(), query, res.getStatus(),
                    System.currentTimeMillis() - start, req.getRemoteAddr(), req.getHeader("Origin"));
        }
    }
}