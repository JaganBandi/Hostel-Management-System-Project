<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminFee" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Fee Details | CampusStay</title>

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

<section class="fee-details-section">

    <h2>Fee Details</h2>

    <p class="fee-details-subtitle">
        View your room rent fee, payment status and balance amount.
    </p>

    <div class="fee-table-box">

        <table class="admin-table">

            <thead>

                <tr>

                    <th>Fee ID</th>

                    <th>Fee Type</th>

                    <th>Total Amount</th>

                    <th>Paid Amount</th>

                    <th>Balance Amount</th>

                    <th>Status</th>

                    <th>Payment Date</th>

                </tr>

            </thead>

            <tbody>

            <%
                List<AdminFee> fees =
                        (List<AdminFee>) request.getAttribute("fees");

                if (fees != null && !fees.isEmpty()) {

                    for (AdminFee fee : fees) {

                        double totalAmount = fee.getAmount();

                        double paidAmount = 0.00;

                        double balanceAmount = totalAmount;

                        if ("PAID".equalsIgnoreCase(fee.getPaymentStatus())) {
                            paidAmount = totalAmount;
                            balanceAmount = 0.00;
                        }
            %>

                <tr>

                    <td><%= fee.getFeeId() %></td>

                    <td><%= fee.getFeeType() %></td>

                    <td>₹ <%= String.format("%,.2f", totalAmount) %></td>

                    <td>₹ <%= String.format("%,.2f", paidAmount) %></td>

                    <td>₹ <%= String.format("%,.2f", balanceAmount) %></td>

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

                </tr>

            <%
                    }

                } else {
            %>

                <tr>

                    <td colspan="7" style="text-align: center;">
                        No fee records found. Book a room first.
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
