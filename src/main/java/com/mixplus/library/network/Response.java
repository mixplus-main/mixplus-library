package com.mixplus.library.network;

import com.google.gson.Gson;

import java.util.Map;


public record Response(
        int statusCode,
        Map<String, Object> body,
        String rawBody
) {
    private static final Gson gson = new Gson();

    public Response(
            int statusCode,
            Map<String, Object> body
    ) {
        this(statusCode, body, gson.toJson(body));
    }

    public boolean isError() {
        return statusCode >= 400;
    }
}
