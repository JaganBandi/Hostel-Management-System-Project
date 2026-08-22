package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.StudentFeeDAO;
import com.campusstay.model.AdminFee;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/fee-details")
public class StudentFeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentFeeDAO feeDAO = new StudentFeeDAO();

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
                feeDAO.getStudentIdByUserId(user.getUserId());

        if (studentId == 0) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/index.html?student=not-found"
            );

            return;
        }

        List<AdminFee> fees =
                feeDAO.getFeesByStudentId(studentId);

        request.setAttribute("fees", fees);

        request.getRequestDispatcher("/fee-details.jsp")
                .forward(request, response);
    }
}
