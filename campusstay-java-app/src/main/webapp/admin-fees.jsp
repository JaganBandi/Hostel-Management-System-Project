<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminFee" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Fee Management | CampusStay</title>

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

            <a href="admin-fees" class="active">Fee Management</a>

            <a href="admin-complaints">Complaints</a>

            <a href="admin-leave-requests">Leave Requests</a>

            <a href="admin-notices">Notices</a>

            <a href="admin-mess-menu">Mess Menu</a>

            <a href="admin-emergency-contacts">Emergency Contacts</a>

            <a href="logout">Logout</a>

        </nav>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Fee Management</h1>

                <p>View and update student hostel fee payment status.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Student Fee Records</h2>

            <p>
                Admin can check fee type, amount, payment status,
                payment date and due amount.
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

            <h2>All Fee Records</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>Fee ID</th>

                            <th>Student</th>

                            <th>Fee Type</th>

                            <th>Amount</th>

                            <th>Status</th>

                            <th>Payment Date</th>

                            <th>Due Amount</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminFee> fees =
                                (List<AdminFee>) request.getAttribute("fees");

                        if (fees != null && !fees.isEmpty()) {

                            for (AdminFee fee : fees) {
                    %>

                        <tr>

                            <td><%= fee.getFeeId() %></td>

                            <td><%= fee.getStudentName() %></td>

                            <td><%= fee.getFeeType() %></td>

                            <td>₹ <%= String.format("%,.2f", fee.getAmount()) %></td>

                            <td>
                                <%
                                    if ("PAID".equalsIgnoreCase(fee.getPaymentStatus())) {
                                %>
                                    <span class="admin-paid-status">PAID</span>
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
                                    if (fee.getPaymentDate() != null) {
                                %>
                                    <%= fee.getPaymentDate() %>
                                <%
                                    } else {
                                %>
                                    Not Paid
                                <%
                                    }
                                %>
                            </td>

                            <td>
                                <%
                                    if ("PAID".equalsIgnoreCase(fee.getPaymentStatus())) {
                                %>
                                    ₹ 0.00
                                <%
                                    } else {
                                %>
                                    ₹ <%= String.format("%,.2f", fee.getAmount()) %>
                                <%
                                    }
                                %>
                            </td>

                            <td>

                                <%
                                    if ("PAID".equalsIgnoreCase(fee.getPaymentStatus())) {
                                %>

                                    <p class="admin-completed-text">
                                        Completed
                                    </p>

                                    <form action="admin-fees" method="post">

                                        <input type="hidden" name="feeId"
                                               value="<%= fee.getFeeId() %>">

                                        <input type="hidden" name="paymentStatus"
                                               value="PENDING">

                                        <button type="submit" class="admin-warning-btn">
                                            Mark Pending
                                        </button>

                                    </form>

                                <%
                                    } else {
                                %>

                                    <form action="admin-fees" method="post">

                                        <input type="hidden" name="feeId"
                                               value="<%= fee.getFeeId() %>">

                                        <input type="hidden" name="paymentStatus"
                                               value="PAID">

                                        <button type="submit" class="admin-submit-btn">
                                            Mark Paid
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

                            <td colspan="8" style="text-align: center;">
                                No fee records found.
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
