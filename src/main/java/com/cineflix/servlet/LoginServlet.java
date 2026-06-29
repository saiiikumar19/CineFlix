package com.cineflix.servlet;

import com.cineflix.dao.UserDAO;

import com.cineflix.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
    private final UserDAO dao = new UserDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String pass  = req.getParameter("password");
        try {
            User u = dao.login(email, pass);
            if (u == null) {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("Login.jsp").forward(req, resp);
                return;
            }
            HttpSession s = req.getSession(true);
            s.setAttribute("user", u);
            resp.sendRedirect("index.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
