package krungthai.gm.rcm.adm.manage.service.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

import static krungthai.gm.rcm.adm.manage.service.common.GMRConstants.GEN_UUID;


@Order(Ordered.HIGHEST_PRECEDENCE)
public class DoFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String requestId = request.getHeader("X-REQUEST-ID");
        if (requestId == null) {
            String uuid = UUID.randomUUID().toString();
            MDC.put(GEN_UUID, uuid);
        } else {
            MDC.put(GEN_UUID, requestId);
        }
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(GEN_UUID);
        }
    }

}