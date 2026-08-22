package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.StudentComplaintDAO;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/complaint-registration")
public class StudentComplaintServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentComplaintDAO complaintDAO =
            new StudentComplaintDAO();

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
                complaintDAO.getStudentIdByUserId(user.getUserId());

        if (studentId == 0) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/students-services.html?student=not-found"
            );

            return;
        }

        String complaintCategory =
                request.getParameter("complaintCategory");

        String complaintTitle =
                request.getParameter("complaintTitle");

        String complaintDescription =
                request.getParameter("complaintDescription");

        boolean added =
                complaintDAO.addComplaint(
                        studentId,
                        complaintCategory,
                        complaintTitle,
                        complaintDescription
                );

        if (added) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/my-complaints?complaint=success"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath() +
                    "/complaint-registration.jsp?complaint=failed"
            );
        }
    }
}
