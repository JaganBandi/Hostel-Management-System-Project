<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminNotice" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Notices | CampusStay</title>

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

<section class="notice-section">

    <h2>Hostel Notices</h2>

    <p class="service-text">
        View hostel announcements and important updates.
    </p>

    <div class="notice-container">

        <%
            List<AdminNotice> notices =
                    (List<AdminNotice>) request.getAttribute("notices");

            if (notices != null && !notices.isEmpty()) {

                for (AdminNotice notice : notices) {
        %>

            <div class="notice-box">

                <h3>📢 <%= notice.getNoticeTitle() %></h3>

                <p>
                    <%= notice.getNoticeDescription() %>
                </p>

                <span>
                    Date: <%= notice.getNoticeDate() %>
                </span>

            </div>

        <%
                }

            } else {
        %>

            <div class="notice-box">

                <h3>📢 No Notices</h3>

                <p>No hostel notices are available right now.</p>

            </div>

        <%
            }
        %>

    </div>

</section>

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
