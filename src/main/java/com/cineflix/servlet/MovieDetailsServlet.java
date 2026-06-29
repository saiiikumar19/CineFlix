package com.cineflix.servlet;

import com.cineflix.dao.MovieDAO;

import com.cineflix.dao.WishlistDAO;
import com.cineflix.model.Movie;
import com.cineflix.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class MovieDetailsServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
    private final MovieDAO movieDao = new MovieDAO();
    private final WishlistDAO wishDao = new WishlistDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id;
        try { id = Integer.parseInt(req.getParameter("id")); }
        catch (Exception e) { resp.sendRedirect("index.jsp"); return; }
        try {
            Movie m = movieDao.findById(id);
            if (m == null) { resp.sendRedirect("index.jsp"); return; }
            req.setAttribute("movie", m);
            User u = (User) req.getSession().getAttribute("user");
            if (u != null) req.setAttribute("inWishlist", wishDao.contains(u.getId(), id));
            req.getRequestDispatcher("MovieDetails.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
