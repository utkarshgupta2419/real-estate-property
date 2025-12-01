package com.estate.property.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public abstract class AbstractController {

    public <T> ResponseEntity<T> generateResponse(T body, HttpStatus status) throws Exception {
        return new ResponseEntity<>(body, status);
    }

    public void updateResponseHeaders(final HttpServletResponse response, final Map<String, String> params) {
        params.forEach(response::setHeader);
    }

}
