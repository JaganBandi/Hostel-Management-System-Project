package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminStudentDAO;
import com.campusstay.model.AdminStudent;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-students")
public class AdminStudentsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminStudentDAO studentDAO = new AdminStudentDAO();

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

        List<AdminStudent> students = studentDAO.getAllStudents();

        request.setAttribute("students", students);

        request.getRequestDispatcher("/admin-students.jsp")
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

        if ("delete".equalsIgnoreCase(action)) {

            int studentId = Integer.parseInt(
                    request.getParameter("studentId")
            );

            boolean deleted = studentDAO.deleteStudent(studentId);

            if (deleted) {
                request.getSession().setAttribute(
                        "successMessage",
                        "Student deleted successfully."
                );
            } else {
                request.getSession().setAttribute(
                        "errorMessage",
                        "Unable to delete student."
                );
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-students"
        );
    }
}
