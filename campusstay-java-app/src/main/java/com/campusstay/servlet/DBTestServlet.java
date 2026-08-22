package com.campusstay.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import com.campusstay.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/db-test")
public class DBTestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Connection connection = DBConnection.getConnection();

        if (connection != null) {

            out.println("<h2 style='color:green;'>Database Connected Successfully</h2>");
            out.println("<p>CampusStay application is connected to MySQL database server.</p>");

            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            out.println("<h2 style='color:red;'>Database Connection Failed</h2>");
            out.println("<p>Please check DBConnection.java, MySQL user, password, IP address, and firewall.</p>");
        }
    }
}
