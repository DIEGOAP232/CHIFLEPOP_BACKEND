package com.chiflepop.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.chiflepop.repository.UsuarioRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // SI NO EXISTE HEADER
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // EXTRAER TOKEN
        jwt = authHeader.substring(7);

        try {

            // EXTRAER EMAIL
            userEmail = jwtService.extractUsername(jwt);

            // SI EXISTE Y NO HAY SESIÓN
            if (userEmail != null
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

               var usuario = usuarioRepository
            		   .findByEmail(userEmail)
            		   .orElse(null);

                // VALIDAR TOKEN
               if (usuario != null && jwtService.isTokenValid(jwt)) {

            	    UsernamePasswordAuthenticationToken authToken =
            	            new UsernamePasswordAuthenticationToken(
            	                    usuario,
            	                    null,
            	                    List.of(new SimpleGrantedAuthority(usuario.getRol()))
            	            );

            	    authToken.setDetails(
            	            new WebAuthenticationDetailsSource()
            	                    .buildDetails(request));

            	    SecurityContextHolder.getContext()
            	            .setAuthentication(authToken);
            	}
            }

        } catch (Exception e) {

            System.out.println("ERROR JWT: " + e.getMessage());

        }

        filterChain.doFilter(request, response);
    }
}