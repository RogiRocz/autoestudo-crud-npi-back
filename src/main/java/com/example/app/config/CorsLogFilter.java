package com.example.app.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Enumeration;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CorsLogFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(CorsLogFilter.class);

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;

        // Log dos cabeçalhos relevantes para CORS
        logger.info("Nova requisição recebida: {} {}", request.getMethod(), request.getRequestURI());
        logger.info("Origin: {}", request.getHeader("Origin"));
        logger.info("Referer: {}", request.getHeader("Referer"));
        logger.info("Host: {}", request.getHeader("Host"));

        // Log de todos os cabeçalhos (para depuração avançada)
        Enumeration<String> headerNames = request.getHeaderNames();
        if (headerNames != null) {
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                logger.trace("Cabeçalho: {} = {}", headerName, request.getHeader(headerName));
            }
        }

        chain.doFilter(req, res);
    }
}
