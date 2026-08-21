package com.yashshree.payflow.security;

import com.yashshree.payflow.service.CustomUserDetailsService;
import com.yashshree.payflow.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        System.out.println("=================================");
        System.out.println("JWT FILTER");
        System.out.println("Request: " + request.getRequestURI());
        System.out.println("Authorization Header: " + authHeader);

        // No Authorization header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            System.out.println("No Bearer token found.");

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        System.out.println("Token received.");
        System.out.println("Token length: " + token.length());

        try {

            boolean valid = jwtService.isTokenValid(token);

            System.out.println("Token valid: " + valid);

            if (valid) {

                String email = jwtService.extractUsername(token);

                System.out.println("Email from token: " + email);

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(email);

                System.out.println(
                        "User loaded: " + userDetails.getUsername()
                );

                System.out.println(
                        "Authorities: " + userDetails.getAuthorities()
                );

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);

                System.out.println(
                        "Authentication successfully set."
                );
                System.out.println(
                        "Current Authentication: " +
                                SecurityContextHolder.getContext().getAuthentication()
                );

                System.out.println(
                        "Current Authorities: " +
                                SecurityContextHolder.getContext()
                                        .getAuthentication()
                                        .getAuthorities()
                );

            } else {

                System.out.println("JWT TOKEN IS INVALID OR EXPIRED.");
            }

        } catch (Exception e) {

            System.out.println("========== JWT ERROR ==========");
            System.out.println("Exception: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
            System.out.println("================================");

            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}