package com.cineflix.servlet;

import com.cineflix.dao.WishlistDAO;

import com.cineflix.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class WishlistServlet extends HttpServlet {
	
	private static final long serialVersionUID=1L;
	
    private final WishlistDAO dao = new WishlistDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("user");
        if (u == null) { resp.sendRedirect("Login.jsp"); return; }
        try {
            req.setAttribute("movies", dao.moviesForUser(u.getId()));
            req.getRequestDispatcher("Wishlist.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException(e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("user");
        if (u == null) { resp.sendRedirect("Login.jsp"); return; }
        String action = req.getParameter("action");
        int movieId;
        try { movieId = Integer.parseInt(req.getParameter("movieId")); }
        catch (NumberFormatException e) { resp.sendRedirect("index.jsp"); return; }

        try {
            if ("remove".equals(action)) dao.remove(u.getId(), movieId);
            else dao.add(u.getId(), movieId);
        } catch (Exception e) { throw new ServletException(e); }

        String redirect = req.getParameter("redirect");
        resp.sendRedirect(redirect != null && !redirect.isBlank() ? redirect : "WishlistServlet");
    }
}
