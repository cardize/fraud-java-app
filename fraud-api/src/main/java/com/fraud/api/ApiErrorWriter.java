package com.fraud.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fraud.application.common.ApiResult;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Writes a JSON {@link ApiResult} error body from inside servlet filters that run BEFORE Spring
 * MVC's message converters. Extracted so filters don't hand-assemble JSON strings (fragile —
 * a stray quote or backslash in the message would produce invalid JSON).
 */
@Component
public class ApiErrorWriter {

    private final ObjectMapper objectMapper;

    public ApiErrorWriter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void write(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(response.getWriter(), ApiResult.fail(message));
    }
}
