package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.RoomBookingDAO;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/room-booking")
public class RoomBookingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final RoomBookingDAO bookingDAO =
            new RoomBookingDAO();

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

        request.setAttribute("username", user.getUsername());

        request.getRequestDispatcher("/room-booking.jsp")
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

        if (!"STUDENT".equalsIgnoreCase(user.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html"
            );

            return;
        }

        String roomIdValue = request.getParameter("roomId");

        if (roomIdValue == null || roomIdValue.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/room-booking?booking=room-required"
            );

            return;
        }

        int roomId = Integer.parseInt(roomIdValue);

        int studentId =
                bookingDAO.getStudentIdByUserId(user.getUserId());

        if (studentId == 0) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/room-booking?booking=profile-not-found"
            );

            return;
        }

        boolean alreadyBooked =
                bookingDAO.hasActiveBooking(studentId);

        if (alreadyBooked) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/room-booking?booking=already-booked"
            );

            return;
        }

        boolean booked =
                bookingDAO.bookRoom(studentId, roomId);

        if (booked) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/room-booking?booking=success"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath() +
                    "/room-booking?booking=failed"
            );
        }
    }
}
