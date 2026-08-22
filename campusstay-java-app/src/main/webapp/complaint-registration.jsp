<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.campusstay.model.User" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Complaint Registration | CampusStay</title>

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

<section class="complaint-section">

    <h2>Complaint Registration</h2>

    <p class="complaint-subtitle">
        Submit your hostel complaint to admin.
    </p>

    <%
        User user = (User) session.getAttribute("user");

        String username = "";

        if (user != null) {
            username = user.getUsername();
        }
    %>

    <div class="complaint-form-box">

        <form action="complaint-registration" method="post">

            <h3>Student Details</h3>

            <label>Student Username</label>

            <input
                type="text"
                value="<%= username %>"
                readonly>

            <h3>Complaint Details</h3>

            <label>Problem Type</label>

            <select name="complaintCategory" required>

                <option value="">Select Problem Type</option>

                <option value="Water Problem">Water Problem</option>

                <option value="Network Problem">Network Problem</option>

                <option value="Cleaning Problem">Cleaning Problem</option>

                <option value="Electricity Problem">Electricity Problem</option>

                <option value="Food Problem">Food Problem</option>

                <option value="Room Maintenance">Room Maintenance</option>

                <option value="Security Problem">Security Problem</option>

                <option value="Other">Other</option>

            </select>

            <label>Complaint Title</label>

            <input
                type="text"
                name="complaintTitle"
                placeholder="Enter complaint title"
                required>

            <label>Write Complaint</label>

            <textarea
                name="complaintDescription"
                placeholder="Write your complaint clearly"
                required></textarea>

            <div class="register-buttons">

                <button type="submit">Submit Complaint</button>

                <button type="reset">Reset</button>

            </div>

        </form>

    </div>

</section>

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
