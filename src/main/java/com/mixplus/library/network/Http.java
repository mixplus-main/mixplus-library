package com.mixplus.library.network;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;



public class Http {
    private static final Gson gson = new Gson();
    private static final HttpClient CLIENT = HttpClient.newHttpClient();


    private Http() {

    }

    public static Response request(String url) throws IOException, InterruptedException {
        return request(url, Duration.ofSeconds(5));
    }

    public static Response request(String url, Duration timeout) throws IOException, InterruptedException {
        return request(URI.create(url), timeout);
    }

    public static Response request(URI uri, Duration timeout) throws IOException, InterruptedException {
        return get(uri, timeout, Map.of());
    }

    public static Response request(
            URI uri,
            String method,
            Duration timeout,
            String body,
            Map<String, String> header
    ) throws IOException, InterruptedException {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(timeout);

        builder.header("Content-Type", "application/json");
        header.forEach(builder::header);

        HttpRequest request = builder
                .method(method, HttpRequest.BodyPublishers.ofString(body))
                .build();

        return send(request);

    }


    public static Response get(
            URI uri,
            Duration timeout,
            Map<String, String> header
    ) throws IOException, InterruptedException{

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(timeout);


        header.forEach(builder::header);

        HttpRequest request = builder.GET().build();

        return send(request);
    }


    public static Response put(
            URI uri,
            Duration timeout,
            Object data
    ) throws IOException, InterruptedException {

        return put(uri, timeout, data, Map.of());
    }

    public static Response put(
            URI uri,
            Duration timeout,
            Object data,
            Map<String, String> header
    ) throws IOException, InterruptedException {
        return request(uri, "PUT", timeout, gson.toJson(data), header);
    }


    public static Response patch(
            URI uri,
            Duration timeout,
            Object data,
            Map<String, String> header
    ) throws IOException, InterruptedException {
        return request(uri, "PATCH", timeout, gson.toJson(data), header);
    }


    public static Response delete(
            URI uri,
            Duration timeout
    ) throws IOException, InterruptedException {

        return delete(uri, timeout, Map.of());
    }

    public static Response delete(
            URI uri,
            Duration timeout,
            Map<String, String> header
    ) throws IOException, InterruptedException {

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(timeout);

        header.forEach(builder::header);

        return send(builder.DELETE().build());
    }


    public static Response post(
            URI uri,
            Duration timeout,
            Object data
    ) throws IOException, InterruptedException {

        return post(uri, timeout, data, Map.of());
    }

    public static Response post(
            URI uri,
            Duration timeout,
            Object data,
            Map<String, String> header
    ) throws IOException, InterruptedException {
        return request(uri, "POST", timeout, gson.toJson(data), header);
    }

    public static Response send(
            HttpRequest request
    ) throws IOException, InterruptedException {

        HttpResponse<String> response =
                CLIENT.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        Map<String, Object> body = Map.of();
        try {
            if (!response.body().isBlank()) {
                Map<String, Object> parsed = gson.fromJson(
                        response.body(),
                        new TypeToken<Map<String, Object>>() {}.getType()
                );

                if (parsed != null) {
                    body = parsed;
                }
            }
        } catch (JsonParseException ignored) {

        }


        return new Response(
                response.statusCode(),
                body,
                response.body()
        );
    }
}
