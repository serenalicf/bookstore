package com.serena.bookstore.config.handler;

import cn.hutool.core.date.DateUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.jose.JOSEException;
import com.serena.bookstore.core.BaseResult;
import com.serena.bookstore.jwt.dto.PayloadDto;
import com.serena.bookstore.jwt.util.JwtUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    //when login successful, add token in response header
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
       //check jwt token
        Object principal = authentication.getPrincipal();
       if(principal instanceof UserDetails) {
           UserDetails userDetails = (UserDetails) principal;
           Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
           List<String> authoritiesList = new ArrayList<>(authorities.size());
           authorities.forEach(authority ->
                   authoritiesList.add(authority.getAuthority())
           );
           Date now = new Date();
           Date exp = DateUtil.offsetSecond(now, 60*60);
           PayloadDto payloadDto = PayloadDto.builder()
                   .sub(userDetails.getUsername())
                   .iat(now.getTime())
                   .exp(exp.getTime())
                   .jti(UUID.randomUUID().toString())
                   .username(userDetails.getUsername())
                   .authorities(authoritiesList)
                   .build();
           String token = null;

           try{
               token = JwtUtil.generateTokenByHMAC(
                       JSONUtil.toJsonStr(payloadDto),
                       SecureUtil.md5(JwtUtil.DEFAULT_SECRET)
               );
               response.setHeader("Authorization",  token);
               response.setContentType("application/json;charset=UTF-8");
               BaseResult result = new BaseResult(HttpServletResponse.SC_OK, "Login successfully");
               response.setStatus(HttpServletResponse.SC_OK);
               PrintWriter out = response.getWriter();
               //jackson json object mapper convert object to json string
               ObjectMapper mapper = new ObjectMapper();
               String json = mapper.writeValueAsString(result);
               out.write(json);
               out.close();
           } catch (JOSEException e) {
               e.printStackTrace();
           }
       }


    }
}
