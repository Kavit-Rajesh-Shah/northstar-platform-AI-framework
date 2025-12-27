package com.arch.northstar.ai.autoconfigure.filter;

import com.arch.northstar.ai.autoconfigure.properties.AiContextProperties;
import com.arch.northstar.ai.context.AiContextHolder;
import com.arch.northstar.ai.context.AiExecutionContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class AiExecutionContextFilter extends OncePerRequestFilter {

    private final AiContextProperties props;

    public AiExecutionContextFilter(AiContextProperties props) {
        this.props = props;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        try {
            AiExecutionContext context = AiExecutionContext.builder()
                    .tenantId(request.getHeader(props.getTenantHeader()))
                    .userId(request.getHeader(props.getUserHeader()))
                    .correlationId(request.getHeader(props.getCorrelationHeader()))
                    .useCase(request.getRequestURI())
                    .build();

            AiContextHolder.set(context);
            chain.doFilter(request, response);

        } finally {
            AiContextHolder.clear();
        }
    }
}
