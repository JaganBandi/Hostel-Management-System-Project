package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.LoginDAO;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        LoginDAO dao = new LoginDAO();

        User user = dao.login(username, password);

        if (user != null) {

            HttpSession session = request.getSession();

            session.setAttribute("user", user);

            session.setMaxInactiveInterval(30 * 60);

            if ("ADMIN".equalsIgnoreCase(user.getRole())) {

                response.sendRedirect(
                        request.getContextPath() + "/admin-dashboard"
                );

            } else if ("STUDENT".equalsIgnoreCase(user.getRole())) {

                response.sendRedirect(
                        request.getContextPath() + "/index.html?login=success"
                );

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/login.html"
                );
            }

        } else {

            response.setContentType("text/html");

            response.getWriter().println("<h2>Invalid Username or Password</h2>");

            response.getWriter().println(
                    "<a href='" + request.getContextPath() +
                    "/login.html'>Try Again</a>"
            );
        }
    }
}
