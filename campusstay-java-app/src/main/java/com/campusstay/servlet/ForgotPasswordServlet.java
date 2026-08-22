package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.ForgotPasswordDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ForgotPasswordDAO forgotPasswordDAO =
            new ForgotPasswordDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String email =
                request.getParameter("email");

        String newPassword =
                request.getParameter("newPassword");

        String confirmPassword =
                request.getParameter("confirmPassword");

        if (username == null || email == null ||
                newPassword == null || confirmPassword == null ||
                username.trim().isEmpty() ||
                email.trim().isEmpty() ||
                newPassword.trim().isEmpty() ||
                confirmPassword.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/forgot-password.html?reset=missing"
            );

            return;
        }

        if (newPassword.length() < 8) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/forgot-password.html?reset=short"
            );

            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/forgot-password.html?reset=mismatch"
            );

            return;
        }

        boolean updated =
                forgotPasswordDAO.resetPassword(
                        username.trim(),
                        email.trim(),
                        newPassword.trim()
                );

        if (updated) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/login.html?reset=success"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath() +
                    "/forgot-password.html?reset=failed"
            );
        }
    }
}
