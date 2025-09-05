package com.serena.bookstore.jwt.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.zip.GZIPOutputStream;

@WebFilter(urlPatterns = "/*", filterName = "compressionFilter")
public class CompressionFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResp = (HttpServletResponse) servletResponse;

        String acceptEncoding = httpReq.getHeader("Accept-Encoding");
        if (acceptEncoding != null && acceptEncoding.contains("gzip")) {
            CompressionResponseWrapper wrapper = new CompressionResponseWrapper(httpResp);

            wrapper.setHeader("Content-Encoding", "gzip");
            filterChain.doFilter(httpReq, wrapper);

            GZIPOutputStream gzip = wrapper.getGZIPOutputStream();
            gzip.finish();
        } else {
            filterChain.doFilter(httpReq, httpResp);
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
