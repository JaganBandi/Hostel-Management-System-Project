<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Room Booking | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body>

<a href="students-services.html" class="back-btn">← Back</a>

<header>

    <h1>CampusStay</h1>

    <p class="tagline">
        Student Hostel Management System
    </p>

    <nav>

        <a href="index.html">Home</a>

        <a href="students-services.html">Student Services</a>

        <a href="rooms.html">Rooms</a>

        <a href="fees.html">Fees</a>

        <a href="complaints.html">Complaints</a>

        <a href="logout">Logout</a>

    </nav>

</header>

<section class="room-booking-section">

    <h2>Room Booking</h2>

    <p class="room-booking-subtitle">
        Select your preferred room type, floor and available room.
    </p>

    <%
        String bookingStatus = request.getParameter("booking");

        if ("success".equals(bookingStatus)) {
    %>

        <p class="admin-success-message">
            Room booked successfully.
        </p>

    <%
        } else if ("already-booked".equals(bookingStatus)) {
    %>

        <p class="admin-error-message">
            You already have one active room booking.
        </p>

    <%
        } else if ("failed".equals(bookingStatus)) {
    %>

        <p class="admin-error-message">
            Room booking failed. Please try another room.
        </p>

    <%
        } else if ("profile-not-found".equals(bookingStatus)) {
    %>

        <p class="admin-error-message">
            Student profile not found. Please register first.
        </p>

    <%
        } else if ("room-required".equals(bookingStatus)) {
    %>

        <p class="admin-error-message">
            Please select one available room.
        </p>

    <%
        }
    %>

    <div class="advanced-booking-container">

        <div class="booking-info-card">

            <h3>👤 Student Details</h3>

            <div class="booking-info-row">

                <span>Username</span>

                <p>
                    <%= request.getAttribute("username") %>
                </p>

            </div>

            <div class="booking-info-row">

                <span>Booking Type</span>

                <p>Hostel Room Booking</p>

            </div>

            <div class="booking-info-row">

                <span>Status</span>

                <p>Student Login Verified</p>

            </div>

        </div>

        <div class="booking-form-card">

            <h3>🛏 Select Room</h3>

            <form action="room-booking" method="post">

                <label>Preferred Room Type</label>

                <select name="preferredRoomType" required>

                    <option value="">Select Room Type</option>

                    <option value="Single Sharing">Single Sharing</option>

                    <option value="Two Sharing">Two Sharing</option>

                    <option value="Three Sharing">Three Sharing</option>

                </select>

                <label>Preferred Floor</label>

                <select name="preferredFloor" required>

                    <option value="">Select Floor</option>

                    <option value="1st Floor">1st Floor</option>

                    <option value="2nd Floor">2nd Floor</option>

                    <option value="3rd Floor">3rd Floor</option>

                </select>

                <label>Available Room</label>

                <select name="roomId" required>

                    <option value="">Choose Available Room</option>

                    <option value="1">A-101 | Single Sharing | 1st Floor | 1 Bed Available</option>

                    <option value="2">A-102 | Single Sharing | 1st Floor | 1 Bed Available</option>

                    <option value="3">B-201 | Two Sharing | 2nd Floor | 2 Beds Available</option>

                    <option value="4">B-202 | Two Sharing | 2nd Floor | 2 Beds Available</option>

                    <option value="5">C-301 | Three Sharing | 3rd Floor | 3 Beds Available</option>

                    <option value="6">C-302 | Three Sharing | 3rd Floor | 3 Beds Available</option>

                </select>

                <label>Booking Date</label>

                <input
                    type="date"
                    name="bookingDate"
                    required>

                <div class="booking-note">

                    <p>
                        One student can book only one active room.
                    </p>

                    <p>
                        After booking, admin can view your room booking details.
                    </p>

                </div>

                <div class="register-buttons">

                    <button type="submit">
                        Book Room
                    </button>

                    <button type="reset">
                        Reset
                    </button>

                </div>

            </form>

        </div>

    </div>

</section>

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
