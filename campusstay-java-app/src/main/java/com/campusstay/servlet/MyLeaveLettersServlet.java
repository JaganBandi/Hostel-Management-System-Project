package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.StudentLeaveDAO;
import com.campusstay.model.AdminLeaveRequest;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-leave-letters")
public class MyLeaveLettersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentLeaveDAO leaveDAO =
            new StudentLeaveDAO();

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

        if (!"STUDENT".equalsIgnoreCase(user.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html"
            );

            return;
        }

        int studentId =
                leaveDAO.getStudentIdByUserId(user.getUserId());

        if (studentId == 0) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/students-services.html?student=not-found"
            );

            return;
        }

        List<AdminLeaveRequest> leaveRequests =
                leaveDAO.getLeaveRequestsByStudentId(studentId);

        request.setAttribute("leaveRequests", leaveRequests);

        request.getRequestDispatcher("/my-leave-letters.jsp")
                .forward(request, response);
    }
}
