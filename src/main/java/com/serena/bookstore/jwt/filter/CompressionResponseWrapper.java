package com.serena.bookstore.jwt.filter;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.zip.GZIPOutputStream;

public class CompressionResponseWrapper extends HttpServletResponseWrapper {
    private final GZIPServletOutputStream gzip;
    private final PrintWriter pw;

    public CompressionResponseWrapper(HttpServletResponse response) throws IOException {
        super(response);
        gzip = new GZIPServletOutputStream(response.getOutputStream());
        pw = new PrintWriter(gzip);
    }

    @Override
    public void setContentLength(int len) {}

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        return gzip;
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        return pw;
    }

    public GZIPOutputStream getGZIPOutputStream() {
        return gzip.getGZIPOutputStream();
    }

}
