<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminLeaveRequest" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Leave Requests | CampusStay</title>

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

            <a href="admin-leave-requests" class="active">Leave Requests</a>

            <a href="admin-notices">Notices</a>

            <a href="admin-mess-menu">Mess Menu</a>

            <a href="admin-emergency-contacts">Emergency Contacts</a>

            <a href="logout">Logout</a>

        </nav>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Leave Requests</h1>

                <p>View, approve and reject student leave requests.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Student Leave Requests</h2>

            <p>
                Admin can approve or reject pending leave requests.
                Approved or rejected requests can be deleted later.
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

            <h2>All Leave Requests</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>ID</th>

                            <th>Student</th>

                            <th>From</th>

                            <th>To</th>

                            <th>Reason</th>

                            <th>Destination</th>

                            <th>Guardian Mobile</th>

                            <th>Request Date</th>

                            <th>Status</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminLeaveRequest> leaveRequests =
                                (List<AdminLeaveRequest>) request.getAttribute("leaveRequests");

                        if (leaveRequests != null && !leaveRequests.isEmpty()) {

                            for (AdminLeaveRequest leaveRequest : leaveRequests) {
                    %>

                        <tr>

                            <td><%= leaveRequest.getLeaveId() %></td>

                            <td><%= leaveRequest.getStudentName() %></td>

                            <td><%= leaveRequest.getLeaveFrom() %></td>

                            <td><%= leaveRequest.getLeaveTo() %></td>

                            <td><%= leaveRequest.getReason() %></td>

                            <td><%= leaveRequest.getDestination() %></td>

                            <td><%= leaveRequest.getGuardianMobile() %></td>

                            <td><%= leaveRequest.getRequestDate() %></td>

                            <td><%= leaveRequest.getApprovalStatus() %></td>

                            <td>

                                <%
                                    if ("PENDING".equalsIgnoreCase(leaveRequest.getApprovalStatus())) {
                                %>

                                    <form action="admin-leave-requests" method="post">

                                        <input type="hidden" name="action" value="updateStatus">

                                        <input type="hidden" name="leaveId"
                                               value="<%= leaveRequest.getLeaveId() %>">

                                        <input type="hidden" name="approvalStatus"
                                               value="APPROVED">

                                        <button type="submit" class="admin-submit-btn">
                                            Approve
                                        </button>

                                    </form>

                                    <form action="admin-leave-requests" method="post">

                                        <input type="hidden" name="action" value="updateStatus">

                                        <input type="hidden" name="leaveId"
                                               value="<%= leaveRequest.getLeaveId() %>">

                                        <input type="hidden" name="approvalStatus"
                                               value="REJECTED">

                                        <button type="submit" class="admin-warning-btn">
                                            Reject
                                        </button>

                                    </form>

                                <%
                                    } else if ("APPROVED".equalsIgnoreCase(leaveRequest.getApprovalStatus())) {
                                %>

                                    <p class="admin-completed-text">
                                        Permission Granted
                                    </p>

                                    <form action="admin-leave-requests"
                                          method="post"
                                          onsubmit="return confirm('Are you sure you want to delete this leave request?');">

                                        <input type="hidden" name="action" value="delete">

                                        <input type="hidden" name="leaveId"
                                               value="<%= leaveRequest.getLeaveId() %>">

                                        <button type="submit" class="admin-delete-btn">
                                            Delete
                                        </button>

                                    </form>

                                <%
                                    } else if ("REJECTED".equalsIgnoreCase(leaveRequest.getApprovalStatus())) {
                                %>

                                    <p class="admin-delete-text">
                                        Permission Rejected
                                    </p>

                                    <form action="admin-leave-requests"
                                          method="post"
                                          onsubmit="return confirm('Are you sure you want to delete this leave request?');">

                                        <input type="hidden" name="action" value="delete">

                                        <input type="hidden" name="leaveId"
                                               value="<%= leaveRequest.getLeaveId() %>">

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

                            <td colspan="10" style="text-align: center;">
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

    </main>

</div>

</body>

</html>
