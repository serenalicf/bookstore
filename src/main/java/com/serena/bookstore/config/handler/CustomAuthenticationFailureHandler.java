package com.serena.bookstore.config.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.serena.bookstore.core.BaseResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;

@Component
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        response.setContentType("text/html;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        PrintWriter out = response.getWriter();
        BaseResult result = new BaseResult(HttpServletResponse.SC_UNAUTHORIZED, "Invalid username or password");
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(result);
        out.write(json);
        out.close();
    }
}
