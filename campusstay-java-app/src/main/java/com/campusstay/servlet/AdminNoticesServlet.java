package com.campusstay.servlet;

import java.io.IOException;
import java.util.List;

import com.campusstay.dao.AdminNoticeDAO;
import com.campusstay.model.AdminNotice;
import com.campusstay.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-notices")
public class AdminNoticesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AdminNoticeDAO noticeDAO = new AdminNoticeDAO();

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

        List<AdminNotice> notices = noticeDAO.getAllNotices();

        request.setAttribute("notices", notices);

        request.getRequestDispatcher("/admin-notices.jsp")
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

        if ("add".equalsIgnoreCase(action)) {

            AdminNotice notice = new AdminNotice();

            notice.setNoticeTitle(request.getParameter("noticeTitle"));
            notice.setNoticeDescription(request.getParameter("noticeDescription"));
            notice.setNoticeDate(request.getParameter("noticeDate"));

            boolean added = noticeDAO.addNotice(notice);

            if (added) {
                session.setAttribute(
                        "successMessage",
                        "Notice added successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to add notice."
                );
            }

        } else if ("delete".equalsIgnoreCase(action)) {

            int noticeId = Integer.parseInt(
                    request.getParameter("noticeId")
            );

            boolean deleted = noticeDAO.deleteNotice(noticeId);

            if (deleted) {
                session.setAttribute(
                        "successMessage",
                        "Notice deleted successfully."
                );
            } else {
                session.setAttribute(
                        "errorMessage",
                        "Unable to delete notice."
                );
            }
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-notices"
        );
    }
}
