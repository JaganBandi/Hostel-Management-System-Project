<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminComplaint" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Complaints | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body>

<a href="students-services.html" class="back-btn">← Back</a>

<header>

    <h1>CampusStay</h1>

    <p class="tagline">Student Hostel Management System</p>

    <nav>

        <a href="index.html">Home</a>

        <a href="students-services.html">Student Services</a>

        <a href="rooms.html">Rooms</a>

        <a href="fees.html">Fees</a>

        <a href="complaints.html">Complaints</a>

        <a href="logout">Logout</a>

    </nav>

</header>

<section class="register-page">

    <h2>My Complaints</h2>

    <p class="register-subtitle">
        Check your submitted complaints and admin status.
    </p>

    <div class="admin-table-wrapper">

        <table class="admin-table">

            <thead>

                <tr>

                    <th>Complaint ID</th>

                    <th>Problem Type</th>

                    <th>Title</th>

                    <th>Description</th>

                    <th>Date</th>

                    <th>Status</th>

                    <th>Resolved At</th>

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

                </tr>

            <%
                    }

                } else {
            %>

                <tr>

                    <td colspan="7" style="text-align: center;">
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

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
