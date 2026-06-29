package com.cineflix.ai;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.cineflix.model.Movie;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class TMDBService {

    private static final String API_KEY =
            "YOUR_TMDB_API_KEY";

    private static final String IMAGE_BASE =
            "https://image.tmdb.org/t/p/w500";

    private final HttpClient client =
            HttpClient.newHttpClient();

    public Movie searchMovie(String title)
            throws IOException, InterruptedException {

        String encoded =
                URLEncoder.encode(
                        title,
                        StandardCharsets.UTF_8
                );

        String url =
                "https://api.themoviedb.org/3/search/movie"
                + "?api_key=" + API_KEY
                + "&query=" + encoded;

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        if(response.statusCode() != 200) {
            return null;
        }

        JsonObject root =
                JsonParser.parseString(
                        response.body()
                ).getAsJsonObject();

        JsonArray results =
                root.getAsJsonArray("results");

        if(results == null || results.isEmpty()) {
            return null;
        }

        JsonObject first =
                results.get(0).getAsJsonObject();

        Movie movie = new Movie();

        movie.setTitle(
                getString(first,"title")
        );

        movie.setOverview(
                getString(first,"overview")
        );

        movie.setRating(
                first.has("vote_average")
                ? first.get("vote_average").getAsDouble()
                : 0.0
        );

        String releaseDate =
                getString(first,"release_date");

        if(!releaseDate.isBlank()
                && releaseDate.length() >= 4) {

            movie.setYear(
                    Integer.parseInt(
                            releaseDate.substring(0,4)
                    )
            );
        }

        String posterPath =
                getString(first,"poster_path");

        if(!posterPath.isBlank()) {

            movie.setPosterUrl(
                    IMAGE_BASE + posterPath
            );
        }

        return movie;
    }

    private String getString(
            JsonObject obj,
            String key) {

        if(!obj.has(key)
                || obj.get(key).isJsonNull()) {
            return "";
        }

        return obj.get(key).getAsString();
    }
}