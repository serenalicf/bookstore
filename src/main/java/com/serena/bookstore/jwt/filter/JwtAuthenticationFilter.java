package com.serena.bookstore.jwt.filter;

import cn.hutool.crypto.SecureUtil;
import com.nimbusds.jose.JOSEException;
import com.serena.bookstore.jwt.dto.PayloadDto;
import com.serena.bookstore.jwt.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    //write filter to intercept request, verify token passed in request header
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token  = request.getHeader("Authorization");
        if(token == null) {
            filterChain.doFilter(request, response);
            return;
        }
        try {
            //if there is token in request header, parse it
            SecurityContextHolder.getContext().setAuthentication(
                    getAuthentication(token));
            filterChain.doFilter(request, response);
        } catch (ParseException | JOSEException e) {
            e.printStackTrace();
        }
    }

    //verify token, parse token, return a UsernamePasswordAuthenticationToken
    private UsernamePasswordAuthenticationToken getAuthentication(String token) throws ParseException, JOSEException {
        PayloadDto payloadDto = JwtUtil.verifyTokenByHMAC(token, SecureUtil.md5(JwtUtil.DEFAULT_SECRET));
        String username = payloadDto.getUsername();
        List<String> roles = payloadDto.getAuthorities();
        Collection<SimpleGrantedAuthority> authorities = new ArrayList<>();

        roles.forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));
        if(username != null) {
            return new UsernamePasswordAuthenticationToken(username, null, authorities);
        }

        return null;
    }
}
