<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Leave Request | CampusStay</title>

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

    <h2>Leave Request</h2>

    <p class="register-subtitle">
        Apply for hostel leave. Admin will approve or reject your request.
    </p>

    <form class="register-form" action="leave-request" method="post">

        <h3>Leave Details</h3>

        <label>Leave From</label>

        <input
            type="date"
            name="leaveFrom"
            required>

        <label>Leave To</label>

        <input
            type="date"
            name="leaveTo"
            required>

        <textarea
            name="reason"
            placeholder="Reason for Leave"
            required></textarea>

        <input
            type="text"
            name="destination"
            placeholder="Destination"
            required>

        <input
            type="tel"
            name="guardianMobile"
            placeholder="Guardian Mobile Number"
            required>

        <div class="register-buttons">

            <button type="submit">Submit Leave Request</button>

            <button type="reset">Reset</button>

        </div>

    </form>

</section>

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
