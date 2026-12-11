package com.example.banking.api;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.slf4j.LoggerFactory;
/** BR-06: deliberately excludes URLs, identities, raw account IDs and payloads. */
@Component
public class AuditFilter extends OncePerRequestFilter {
    @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
        String id=UUID.randomUUID().toString();req.setAttribute("correlationId",id);res.setHeader("X-Correlation-Id",id);res.setHeader("Cache-Control","no-store");
        boolean completed=false;
        try{chain.doFilter(req,res);completed=true;}finally{LoggerFactory.getLogger(AuditFilter.class).info("correlationId={} timestamp={} outcome={}",id,Instant.now(),completed?res.getStatus():500);}
    }
}
