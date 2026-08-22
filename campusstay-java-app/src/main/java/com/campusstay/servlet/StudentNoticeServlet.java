package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.StudentNoticeDAO;
import com.campusstay.model.AdminNotice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-notices")
public class StudentNoticeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentNoticeDAO noticeDAO =
            new StudentNoticeDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<AdminNotice> notices =
                noticeDAO.getAllNotices();

        request.setAttribute("notices", notices);

        request.getRequestDispatcher("/student-notices.jsp")
                .forward(request, response);
    }
}
