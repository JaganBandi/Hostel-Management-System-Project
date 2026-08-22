package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminComplaintDAO;
import com.campusstay.model.AdminComplaint;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-complaints")
public class AdminComplaintsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminComplaintDAO complaintDAO =
            new AdminComplaintDAO();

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

        List<AdminComplaint> complaints =
                complaintDAO.getAllComplaints();

        request.setAttribute("complaints", complaints);

        request.getRequestDispatcher("/admin-complaints.jsp")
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

        int complaintId = Integer.parseInt(
                request.getParameter("complaintId")
        );

        if ("updateStatus".equalsIgnoreCase(action)) {

            String complaintStatus =
                    request.getParameter("complaintStatus");

            boolean updated =
                    complaintDAO.updateComplaintStatus(
                            complaintId,
                            complaintStatus
                    );

            if (updated) {
                session.setAttribute(
                        "successMessage",
                        "Complaint status updated successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to update complaint status."
                );
            }

        } else if ("delete".equalsIgnoreCase(action)) {

            boolean deleted =
                    complaintDAO.deleteComplaint(complaintId);

            if (deleted) {
                session.setAttribute(
                        "successMessage",
                        "Complaint deleted successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Only resolved complaints can be deleted."
                );
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-complaints"
        );
    }
}
