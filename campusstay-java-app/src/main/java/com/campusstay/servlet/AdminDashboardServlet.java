package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.AdminDashboardDAO;
import com.campusstay.model.AdminDashboardStats;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html"
            );

            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html"
            );

            return;
        }

        AdminDashboardDAO dashboardDAO = new AdminDashboardDAO();

        AdminDashboardStats stats = dashboardDAO.getDashboardStats();

        request.setAttribute("stats", stats);

        request.getRequestDispatcher("/admin-dashboard.jsp")
                .forward(request, response);
    }
}
