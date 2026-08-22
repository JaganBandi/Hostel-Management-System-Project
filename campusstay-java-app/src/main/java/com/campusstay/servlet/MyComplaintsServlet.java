package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.StudentComplaintDAO;
import com.campusstay.model.AdminComplaint;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-complaints")
public class MyComplaintsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentComplaintDAO complaintDAO =
            new StudentComplaintDAO();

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
                complaintDAO.getStudentIdByUserId(user.getUserId());

        if (studentId == 0) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/students-services.html?student=not-found"
            );

            return;
        }

        List<AdminComplaint> complaints =
                complaintDAO.getComplaintsByStudentId(studentId);

        request.setAttribute("complaints", complaints);

        request.getRequestDispatcher("/my-complaints.jsp")
                .forward(request, response);
    }
}
