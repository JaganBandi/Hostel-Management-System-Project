package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminFeeDAO;
import com.campusstay.model.AdminFee;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-fees")
public class AdminFeesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminFeeDAO feeDAO = new AdminFeeDAO();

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

        List<AdminFee> fees = feeDAO.getAllFees();

        request.setAttribute("fees", fees);

        request.getRequestDispatcher("/admin-fees.jsp")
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

        int feeId = Integer.parseInt(
                request.getParameter("feeId")
        );

        String paymentStatus =
                request.getParameter("paymentStatus");

        boolean updated =
                feeDAO.updatePaymentStatus(
                        feeId,
                        paymentStatus
                );

        if (updated) {
            session.setAttribute(
                    "successMessage",
                    "Fee payment status updated successfully."
            );
        } else {
            session.setAttribute(
                    "errorMessage",
                    "Unable to update fee payment status."
            );
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-fees"
        );
    }
}
