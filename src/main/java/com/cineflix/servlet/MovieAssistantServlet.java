package com.cineflix.servlet;

import com.cineflix.ai.OllamaService;
import com.cineflix.ai.TMDBService;
import com.cineflix.model.Movie;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/movieAssistant")
public class MovieAssistantServlet
        extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final OllamaService ollama =
            new OllamaService();

    private final TMDBService tmdb =
            new TMDBService();

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String story =
                req.getParameter("story");

        if(story == null || story.isBlank()) {

            req.setAttribute(
                    "error",
                    "Please enter a movie story."
            );

            req.getRequestDispatcher(
                    "MovieAssistant.jsp"
            ).forward(req, resp);

            return;
        }

        try {

            String movieTitle =
                    ollama.identifyMovie(story);

            Movie movie =
                    tmdb.searchMovie(movieTitle);

            req.setAttribute(
                    "story",
                    story
            );

            req.setAttribute(
                    "aiMovieTitle",
                    movieTitle
            );

            req.setAttribute(
                    "movie",
                    movie
            );

            req.getRequestDispatcher(
                    "MovieAssistant.jsp"
            ).forward(req, resp);

        }
        catch(Exception e) {

            req.setAttribute(
                    "error",
                    e.getMessage()
            );

            req.getRequestDispatcher(
                    "MovieAssistant.jsp"
            ).forward(req, resp);
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher(
                "MovieAssistant.jsp"
        ).forward(req, resp);
    }
}