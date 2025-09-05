package com.serena.bookstore.jwt.filter;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;

import java.io.IOException;
import java.util.zip.GZIPOutputStream;

public class GZIPServletOutputStream extends ServletOutputStream {
    private GZIPOutputStream gzip;

    public GZIPServletOutputStream(ServletOutputStream sos) throws IOException {
        this.gzip = new GZIPOutputStream(sos);
    }

    @Override
    public boolean isReady() {
        return true;
    }

    @Override
    public void setWriteListener(WriteListener writeListener) {

    }

    @Override
    public void write(int data) throws IOException {
        gzip.write(data);
    }

    public GZIPOutputStream getGZIPOutputStream() {
        return gzip;
    }
}
