package com.alura.literalura.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExtractData {
    private final URI endpoint = URI.create("http://gutendex.com/books/");
    private final URI searchEndpoint = URI.create("http://gutendex.com/books/?search=");

    public String getPageFrom(String title) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(searchEndpoint+title.replace(" ", "%20").toLowerCase()))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public String getBookById(String id) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint + id))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public String getBooksByGenre(String genre) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint + "?topic=" + genre.replace(" ", "%20").toLowerCase()))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public String getBooksByLanguage(String language) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint + "?languages=" + language.toLowerCase()))
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
