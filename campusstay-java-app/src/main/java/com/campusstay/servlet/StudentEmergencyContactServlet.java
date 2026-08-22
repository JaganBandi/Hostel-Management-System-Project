package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.StudentEmergencyContactDAO;
import com.campusstay.model.AdminEmergencyContact;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-emergency-contact")
public class StudentEmergencyContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentEmergencyContactDAO contactDAO =
            new StudentEmergencyContactDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<AdminEmergencyContact> contacts =
                contactDAO.getAllEmergencyContacts();

        request.setAttribute("contacts", contacts);

        request.getRequestDispatcher("/student-emergency-contact.jsp")
                .forward(request, response);
    }
}
