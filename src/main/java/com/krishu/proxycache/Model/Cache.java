package com.krishu.proxycache.Model;

import org.springframework.http.HttpHeaders;

public class Cache {
    private int statusCode;
    private String data;
    private HttpHeaders headers;

    public Cache(){}

    public Cache(int statusCode, String data, HttpHeaders headers) {
        this.statusCode = statusCode;
        this.data = data;
        this.headers = headers;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public HttpHeaders getHeaders() {
        return headers;
    }

    public void setHeaders(HttpHeaders headers) {
        this.headers = headers;
    }
}
