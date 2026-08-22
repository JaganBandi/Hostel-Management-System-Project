package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminEmergencyContactDAO;
import com.campusstay.model.AdminEmergencyContact;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-emergency-contacts")
public class AdminEmergencyContactsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminEmergencyContactDAO contactDAO =
            new AdminEmergencyContactDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        List<AdminEmergencyContact> contacts =
                contactDAO.getAllEmergencyContacts();

        request.setAttribute("contacts", contacts);

        request.getRequestDispatcher("/admin-emergency-contacts.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String action = request.getParameter("action");

        if ("add".equalsIgnoreCase(action)) {

            AdminEmergencyContact contact =
                    new AdminEmergencyContact();

            contact.setContactName(request.getParameter("contactName"));
            contact.setDesignation(request.getParameter("designation"));
            contact.setPhoneNumber(request.getParameter("phoneNumber"));
            contact.setEmail(request.getParameter("email"));
            contact.setAvailability(request.getParameter("availability"));

            boolean added = contactDAO.addEmergencyContact(contact);

            if (added) {
                session.setAttribute("successMessage", "Emergency contact added successfully.");
            } else {
                session.setAttribute("errorMessage", "Unable to add emergency contact.");
            }

        } else if ("update".equalsIgnoreCase(action)) {

            AdminEmergencyContact contact =
                    new AdminEmergencyContact();

            contact.setContactId(
                    Integer.parseInt(request.getParameter("contactId"))
            );

            contact.setContactName(request.getParameter("contactName"));
            contact.setDesignation(request.getParameter("designation"));
            contact.setPhoneNumber(request.getParameter("phoneNumber"));
            contact.setEmail(request.getParameter("email"));
            contact.setAvailability(request.getParameter("availability"));

            boolean updated =
                    contactDAO.updateEmergencyContact(contact);

            if (updated) {
                session.setAttribute("successMessage", "Emergency contact updated successfully.");
            } else {
                session.setAttribute("errorMessage", "Unable to update emergency contact.");
            }

        } else if ("delete".equalsIgnoreCase(action)) {

            int contactId = Integer.parseInt(
                    request.getParameter("contactId")
            );

            boolean deleted =
                    contactDAO.deleteEmergencyContact(contactId);

            if (deleted) {
                session.setAttribute("successMessage", "Emergency contact deleted successfully.");
            } else {
                session.setAttribute("errorMessage", "Unable to delete emergency contact.");
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-emergency-contacts"
        );
    }
}
