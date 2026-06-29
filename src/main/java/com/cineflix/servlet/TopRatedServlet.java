package com.cineflix.servlet;

import com.cineflix.dao.MovieDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class TopRatedServlet extends HttpServlet {
	
	private static final long serialVersionUID=1L;
	
    private final MovieDAO dao = new MovieDAO();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (req.getSession().getAttribute("user") == null) {
            resp.sendRedirect("Login.jsp"); return;
        }
        try {
            req.setAttribute("movies", dao.findTopRated());
            req.getRequestDispatcher("TopRated.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
