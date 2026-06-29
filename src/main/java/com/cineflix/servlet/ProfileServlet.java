package com.cineflix.servlet;

import com.cineflix.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("user");
        if (u == null) { resp.sendRedirect("Login.jsp"); return; }
        req.getRequestDispatcher("Profile.jsp").forward(req, resp);
    }
}
