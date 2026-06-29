package com.cineflix.servlet;

import com.cineflix.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SignupServlet extends HttpServlet {
	
	private static final long serialVersionUID=1L;
	
    private final UserDAO dao = new UserDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name  = req.getParameter("name");
        String email = req.getParameter("email");
        String pass  = req.getParameter("password");

        try {
            if (name == null || email == null || pass == null
                || name.isBlank() || email.isBlank() || pass.isBlank()) {
                req.setAttribute("error", "All fields are required.");
                req.getRequestDispatcher("Signup.jsp").forward(req, resp);
                return;
            }
            if (dao.emailExists(email)) {
                req.setAttribute("error", "Email already registered. Try logging in.");
                req.getRequestDispatcher("Signup.jsp").forward(req, resp);
                return;
            }
            dao.register(name, email, pass);
            resp.sendRedirect("Login.jsp?registered=1");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
