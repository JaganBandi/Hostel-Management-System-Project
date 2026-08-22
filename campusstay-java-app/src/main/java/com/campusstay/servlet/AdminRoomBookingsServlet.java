package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminRoomBookingDAO;
import com.campusstay.model.RoomBooking;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-bookings")
public class AdminRoomBookingsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminRoomBookingDAO bookingDAO =
            new AdminRoomBookingDAO();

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

        List<RoomBooking> bookings = bookingDAO.getAllBookings();

        request.setAttribute("bookings", bookings);

        request.getRequestDispatcher("/admin-bookings.jsp")
                .forward(request, response);
    }
}
