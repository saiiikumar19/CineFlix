package com.cineflix.servlet;

import com.cineflix.dao.MovieDAO;

import com.cineflix.model.Movie;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
    private final MovieDAO dao = new MovieDAO();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String q = req.getParameter("q");
        try {
            if (q != null && !q.isBlank()) {
                List<Movie> results = dao.search(q.trim());
                req.setAttribute("results", results);
                req.setAttribute("query", q);
                if (results.isEmpty())
                    req.setAttribute("notFound", "movie is not added into database");
            }
            req.getRequestDispatcher("Search.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
