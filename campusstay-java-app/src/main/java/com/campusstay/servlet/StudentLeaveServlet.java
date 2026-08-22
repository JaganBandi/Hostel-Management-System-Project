package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.StudentLeaveDAO;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/leave-request")
public class StudentLeaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentLeaveDAO leaveDAO =
            new StudentLeaveDAO();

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

        String leaveFrom =
                request.getParameter("leaveFrom");

        String leaveTo =
                request.getParameter("leaveTo");

        String reason =
                request.getParameter("reason");

        String destination =
                request.getParameter("destination");

        String guardianMobile =
                request.getParameter("guardianMobile");

        boolean added =
                leaveDAO.addLeaveRequest(
                        studentId,
                        leaveFrom,
                        leaveTo,
                        reason,
                        destination,
                        guardianMobile
                );

        if (added) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/my-leave-letters?leave=success"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath() +
                    "/leave-request.jsp?leave=failed"
            );
        }
    }
}
