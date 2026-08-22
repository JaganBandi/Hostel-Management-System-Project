package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminLeaveRequestDAO;
import com.campusstay.model.AdminLeaveRequest;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-leave-requests")
public class AdminLeaveRequestsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminLeaveRequestDAO leaveRequestDAO =
            new AdminLeaveRequestDAO();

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

        List<AdminLeaveRequest> leaveRequests =
                leaveRequestDAO.getAllLeaveRequests();

        request.setAttribute("leaveRequests", leaveRequests);

        request.getRequestDispatcher("/admin-leave-requests.jsp")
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

        int leaveId = Integer.parseInt(
                request.getParameter("leaveId")
        );

        if ("updateStatus".equalsIgnoreCase(action)) {

            String approvalStatus =
                    request.getParameter("approvalStatus");

            boolean updated =
                    leaveRequestDAO.updateLeaveStatus(
                            leaveId,
                            approvalStatus,
                            user.getUserId()
                    );

            if (updated) {
                session.setAttribute(
                        "successMessage",
                        "Leave request status updated successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to update leave request status."
                );
            }

        } else if ("delete".equalsIgnoreCase(action)) {

            boolean deleted =
                    leaveRequestDAO.deleteLeaveRequest(leaveId);

            if (deleted) {
                session.setAttribute(
                        "successMessage",
                        "Leave request deleted successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Only approved or rejected leave requests can be deleted."
                );
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-leave-requests"
        );
    }
}
