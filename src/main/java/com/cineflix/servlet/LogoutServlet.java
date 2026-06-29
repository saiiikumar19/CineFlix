package com.cineflix.servlet;

import jakarta.servlet.http.*;

import java.io.IOException;

public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s != null) s.invalidate();
        resp.sendRedirect("index.jsp");
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        doGet(req, resp);
    }
}
