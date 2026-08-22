<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminLeaveRequest" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Leave Letters | CampusStay</title>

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

    <h2>My Leave Letters</h2>

    <p class="register-subtitle">
        Check your leave request approval status.
    </p>

    <div class="admin-table-wrapper">

        <table class="admin-table">

            <thead>

                <tr>

                    <th>Leave ID</th>

                    <th>From</th>

                    <th>To</th>

                    <th>Reason</th>

                    <th>Destination</th>

                    <th>Guardian Mobile</th>

                    <th>Request Date</th>

                    <th>Status</th>

                </tr>

            </thead>

            <tbody>

            <%
                List<AdminLeaveRequest> leaveRequests =
                        (List<AdminLeaveRequest>) request.getAttribute("leaveRequests");

                if (leaveRequests != null && !leaveRequests.isEmpty()) {

                    for (AdminLeaveRequest leave : leaveRequests) {
            %>

                <tr>

                    <td><%= leave.getLeaveId() %></td>

                    <td><%= leave.getLeaveFrom() %></td>

                    <td><%= leave.getLeaveTo() %></td>

                    <td><%= leave.getReason() %></td>

                    <td><%= leave.getDestination() %></td>

                    <td><%= leave.getGuardianMobile() %></td>

                    <td><%= leave.getRequestDate() %></td>

                    <td>

                        <%
                            String status = leave.getApprovalStatus();

                            if ("APPROVED".equalsIgnoreCase(status)) {
                        %>

                            <span class="admin-paid-status">APPROVED</span>

                        <%
                            } else if ("REJECTED".equalsIgnoreCase(status)) {
                        %>

                            <span class="admin-delete-text">REJECTED</span>

                        <%
                            } else {
                        %>

                            <span class="admin-pending-status">PENDING</span>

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

                    <td colspan="8" style="text-align: center;">
                        No leave requests found.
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
