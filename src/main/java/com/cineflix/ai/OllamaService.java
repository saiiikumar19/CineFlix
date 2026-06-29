package com.cineflix.ai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class OllamaService {

    private static final String OLLAMA_URL =
            "http://localhost:11434/api/generate";

    private static final String MODEL =
            "gemma3:4b";

    private final HttpClient client =
            HttpClient.newHttpClient();

    public String identifyMovie(String story)
            throws IOException, InterruptedException {

        String prompt = """
                You are a movie identification assistant.

                Identify the most likely movie title from the user's story.

                Story:
                %s

                Return ONLY the movie title.
                Do not provide explanation.
                """.formatted(story);

        String requestBody = """
                {
                  "model":"%s",
                  "prompt":%s,
                  "stream":false
                }
                """.formatted(
                        MODEL,
                        toJsonString(prompt)
                );

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create(OLLAMA_URL))
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .POST(
                                HttpRequest.BodyPublishers
                                        .ofString(requestBody)
                        )
                        .build();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        if (response.statusCode() != 200) {

            throw new RuntimeException(
                    "Ollama API Error : "
                            + response.statusCode()
            );
        }

        JsonObject json =
                JsonParser.parseString(
                        response.body()
                ).getAsJsonObject();

        String movieTitle =
                json.get("response")
                        .getAsString()
                        .trim();

        movieTitle =
                movieTitle.replace("\"", "");

        return movieTitle;
    }

    private String toJsonString(String text) {

        return "\"" +
                text
                        .replace("\\", "\\\\")
                        .replace("\"", "\\\"")
                        .replace("\n", "\\n")
                + "\"";
    }
}