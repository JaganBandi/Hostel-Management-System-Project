<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminComplaint" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Complaints | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body class="admin-body">

<div class="admin-wrapper">

    <aside class="admin-sidebar">

        <h2>CampusStay</h2>

        <a href="admin-dashboard">Dashboard</a>

        <a href="admin-students">Manage Students</a>

        <a href="admin-rooms">Manage Rooms</a>

        <a href="admin-bookings">Room Bookings</a>

        <a href="admin-fees">Fee Management</a>

        <a href="admin-complaints">Complaints</a>

        <a href="admin-leave-requests">Leave Requests</a>

        <a href="admin-notices">Notices</a>

        <a href="admin-mess-menu">Mess Menu</a>

        <a href="admin-emergency-contacts">Emergency Contacts</a>

        <a href="logout">Logout</a>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <h1>Complaints</h1>

            <span class="admin-badge">Admin Panel</span>

        </div>

        <section class="admin-panel">

            <h2>Student Complaints</h2>

            <p>
                View student complaints and update complaint status.
            </p>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>ID</th>

                            <th>Student Name</th>

                            <th>Problem Type</th>

                            <th>Title</th>

                            <th>Description</th>

                            <th>Date</th>

                            <th>Status</th>

                            <th>Resolved At</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminComplaint> complaints =
                                (List<AdminComplaint>) request.getAttribute("complaints");

                        if (complaints != null && !complaints.isEmpty()) {

                            for (AdminComplaint complaint : complaints) {
                    %>

                        <tr>

                            <td><%= complaint.getComplaintId() %></td>

                            <td><%= complaint.getStudentName() %></td>

                            <td><%= complaint.getComplaintCategory() %></td>

                            <td><%= complaint.getComplaintTitle() %></td>

                            <td><%= complaint.getComplaintDescription() %></td>

                            <td><%= complaint.getComplaintDate() %></td>

                            <td>

                                <%
                                    String status = complaint.getComplaintStatus();

                                    if ("RESOLVED".equalsIgnoreCase(status)) {
                                %>

                                    <span class="admin-paid-status">RESOLVED</span>

                                <%
                                    } else if ("IN_PROGRESS".equalsIgnoreCase(status)) {
                                %>

                                    <span class="admin-warning-btn">IN PROGRESS</span>

                                <%
                                    } else {
                                %>

                                    <span class="admin-pending-status">PENDING</span>

                                <%
                                    }
                                %>

                            </td>

                            <td>

                                <%
                                    if (complaint.getResolvedAt() != null) {
                                %>

                                    <%= complaint.getResolvedAt() %>

                                <%
                                    } else {
                                %>

                                    Not Resolved

                                <%
                                    }
                                %>

                            </td>

                            <td>

                                <%
                                    if ("PENDING".equalsIgnoreCase(complaint.getComplaintStatus())) {
                                %>

                                    <form action="admin-complaints" method="post">

                                        <input type="hidden" name="complaintId" value="<%= complaint.getComplaintId() %>">

                                        <input type="hidden" name="action" value="in-progress">

                                        <button type="submit" class="admin-warning-btn">
                                            In Progress
                                        </button>

                                    </form>

                                <%
                                    } else if ("IN_PROGRESS".equalsIgnoreCase(complaint.getComplaintStatus())) {
                                %>

                                    <form action="admin-complaints" method="post">

                                        <input type="hidden" name="complaintId" value="<%= complaint.getComplaintId() %>">

                                        <input type="hidden" name="action" value="resolve">

                                        <button type="submit" class="admin-submit-btn">
                                            Resolve
                                        </button>

                                    </form>

                                <%
                                    } else {
                                %>

                                    <form action="admin-complaints" method="post">

                                        <input type="hidden" name="complaintId" value="<%= complaint.getComplaintId() %>">

                                        <input type="hidden" name="action" value="delete">

                                        <button type="submit" class="admin-delete-btn">
                                            Delete
                                        </button>

                                    </form>

                                <%
                                    }
                                %>

                            </td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="9" style="text-align: center;">
                                No complaints found.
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
