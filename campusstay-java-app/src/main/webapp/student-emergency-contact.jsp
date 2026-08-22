<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminEmergencyContact" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Emergency Contact | CampusStay</title>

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

    <h2>Emergency Contacts</h2>

    <p class="service-text">
        Contact hostel support, police, hospital or fire station in case of emergency.
    </p>

    <div class="notice-container">

        <%
            List<AdminEmergencyContact> contacts =
                    (List<AdminEmergencyContact>) request.getAttribute("contacts");

            if (contacts != null && !contacts.isEmpty()) {

                for (AdminEmergencyContact contact : contacts) {
        %>

            <div class="notice-box">

                <h3>📞 <%= contact.getContactName() %></h3>

                <p>
                    <strong>Designation:</strong>
                    <%= contact.getDesignation() %>
                </p>

                <p>
                    <strong>Phone:</strong>
                    <%= contact.getPhoneNumber() %>
                </p>

                <p>
                    <strong>Email:</strong>
                    <%= contact.getEmail() %>
                </p>

                <span>
                    Availability: <%= contact.getAvailability() %>
                </span>

                <br>

                <a class="call-btn" href="tel:<%= contact.getPhoneNumber() %>">
                    📞 Call Now
                </a>

            </div>

        <%
                }

            } else {
        %>

            <div class="notice-box">

                <h3>📞 No Contacts</h3>

                <p>No emergency contacts are available right now.</p>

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
