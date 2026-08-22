package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminMessMenuDAO;
import com.campusstay.model.AdminMessMenu;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-mess-menu")
public class AdminMessMenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminMessMenuDAO messMenuDAO =
            new AdminMessMenuDAO();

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

        List<AdminMessMenu> messMenus =
                messMenuDAO.getAllMessMenus();

        request.setAttribute("messMenus", messMenus);

        request.getRequestDispatcher("/admin-mess-menu.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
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

        String action = request.getParameter("action");

        if ("add".equalsIgnoreCase(action)) {

            AdminMessMenu menu = new AdminMessMenu();

            menu.setDayOfWeek(request.getParameter("dayOfWeek"));
            menu.setBreakfast(request.getParameter("breakfast"));
            menu.setLunch(request.getParameter("lunch"));
            menu.setSnacks(request.getParameter("snacks"));
            menu.setDinner(request.getParameter("dinner"));
            menu.setUpdatedBy(user.getUserId());

            boolean added = messMenuDAO.addMessMenu(menu);

            if (added) {
                session.setAttribute(
                        "successMessage",
                        "Mess menu added successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to add mess menu."
                );
            }

        } else if ("update".equalsIgnoreCase(action)) {

            AdminMessMenu menu = new AdminMessMenu();

            menu.setMenuId(
                    Integer.parseInt(request.getParameter("menuId"))
            );

            menu.setDayOfWeek(request.getParameter("dayOfWeek"));
            menu.setBreakfast(request.getParameter("breakfast"));
            menu.setLunch(request.getParameter("lunch"));
            menu.setSnacks(request.getParameter("snacks"));
            menu.setDinner(request.getParameter("dinner"));
            menu.setUpdatedBy(user.getUserId());

            boolean updated = messMenuDAO.updateMessMenu(menu);

            if (updated) {
                session.setAttribute(
                        "successMessage",
                        "Mess menu updated successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to update mess menu."
                );
            }

        } else if ("delete".equalsIgnoreCase(action)) {

            int menuId = Integer.parseInt(
                    request.getParameter("menuId")
            );

            boolean deleted = messMenuDAO.deleteMessMenu(menuId);

            if (deleted) {
                session.setAttribute(
                        "successMessage",
                        "Mess menu deleted successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to delete mess menu."
                );
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-mess-menu"
        );
    }
}
