<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminNotice" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Notices Management | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body class="admin-body">

<div class="admin-wrapper">

    <aside class="admin-sidebar">

        <h2>CampusStay</h2>

        <p>Admin Panel</p>

        <nav class="admin-menu">

            <a href="admin-dashboard">Dashboard</a>

            <a href="admin-students">Manage Students</a>

            <a href="admin-rooms">Manage Rooms</a>

            <a href="admin-bookings">Room Bookings</a>

            <a href="admin-fees">Fee Management</a>

            <a href="admin-complaints">Complaints</a>

            <a href="admin-leave-requests">Leave Requests</a>

            <a href="admin-notices" class="active">Notices</a>

            <a href="admin-mess-menu">Mess Menu</a>

            <a href="admin-emergency-contacts">Emergency Contacts</a>

            <a href="logout">Logout</a>

        </nav>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Notices Management</h1>

                <p>Add, view and delete hostel notices.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Hostel Notices</h2>

            <p>
                Admin can publish important hostel announcements
                and delete old notices.
            </p>

        </section>

        <%
            String successMessage = (String) session.getAttribute("successMessage");
            String errorMessage = (String) session.getAttribute("errorMessage");

            if (successMessage != null) {
        %>

            <div class="admin-success-message">
                <%= successMessage %>
            </div>

        <%
                session.removeAttribute("successMessage");
            }

            if (errorMessage != null) {
        %>

            <div class="admin-error-message">
                <%= errorMessage %>
            </div>

        <%
                session.removeAttribute("errorMessage");
            }
        %>

        <section class="admin-panel">

            <h2>Add New Notice</h2>

            <form class="admin-form" action="admin-notices" method="post">

                <input type="hidden" name="action" value="add">

                <div class="admin-form-group">

                    <label>Notice Title</label>

                    <input
                        type="text"
                        name="noticeTitle"
                        placeholder="Enter notice title"
                        required>

                </div>

                <div class="admin-form-group">

                    <label>Notice Description</label>

                    <textarea
                        name="noticeDescription"
                        placeholder="Enter notice description"
                        rows="4"
                        required></textarea>

                </div>

                <div class="admin-form-group">

                    <label>Notice Date</label>

                    <input
                        type="date"
                        name="noticeDate"
                        required>

                </div>

                <button type="submit" class="admin-submit-btn">
                    Add Notice
                </button>

            </form>

        </section>

        <section class="admin-panel" style="margin-top: 25px;">

            <h2>All Notices</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>Notice ID</th>

                            <th>Title</th>

                            <th>Description</th>

                            <th>Date</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminNotice> notices =
                                (List<AdminNotice>) request.getAttribute("notices");

                        if (notices != null && !notices.isEmpty()) {

                            for (AdminNotice notice : notices) {
                    %>

                        <tr>

                            <td><%= notice.getNoticeId() %></td>

                            <td><%= notice.getNoticeTitle() %></td>

                            <td><%= notice.getNoticeDescription() %></td>

                            <td><%= notice.getNoticeDate() %></td>

                            <td>

                                <form action="admin-notices"
                                      method="post"
                                      onsubmit="return confirm('Are you sure you want to delete this notice?');">

                                    <input type="hidden" name="action" value="delete">

                                    <input type="hidden" name="noticeId"
                                           value="<%= notice.getNoticeId() %>">

                                    <button type="submit" class="admin-delete-btn">
                                        Delete
                                    </button>

                                </form>

                            </td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="5" style="text-align: center;">
                                No notices found.
                            </td>

                        </tr>

                    <%
                        }
                    %>

                    </tbody>

                </table>

            </div>

        </section>

    </main>

</div>

</body>

</html>
