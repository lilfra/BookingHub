package com.bookinghub.bookinghub.config;

import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.repository.UtenteRepository;
import com.bookinghub.bookinghub.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.User;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JWTService jwtService;
    private final UtenteRepository utenteRepository;

    public JwtAuthenticationFilter(JWTService jwtService, UtenteRepository utenteRepository) {
        this.jwtService = jwtService;
        this.utenteRepository = utenteRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println(">>> JwtAuthenticationFilter: richiesta a " + request.getRequestURI());
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);
        if (!jwtService.isTokenValid(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        Long idUtente = jwtService.extractUserId(token);
        Utente.RuoloUtente ruolo;
        if (jwtService.extractRole(token) == null) {
            System.out.println("Péorcodio");
            filterChain.doFilter(request, response);
            return;
        }
        System.out.println("Ruolo valido");

        ruolo = Utente.RuoloUtente.valueOf(jwtService.extractRole(token));

        var maybeUtente = utenteRepository.findById(idUtente);
        if (maybeUtente.isEmpty()){
            filterChain.doFilter(request, response);
            return;
        }
        System.out.println("Utente presente");

        Utente utente = maybeUtente.get();
        String roleName = "ROLE_" + ruolo.name();
        GrantedAuthority authority = new SimpleGrantedAuthority(roleName);
        List<GrantedAuthority> authorities = List.of(authority);

        Authentication authentication = new UsernamePasswordAuthenticationToken(utente, null, authorities);

        SecurityContextHolder.getContext().setAuthentication(authentication);
        System.out.println("Autenticazione completa");
        filterChain.doFilter(request, response);
    }
}
