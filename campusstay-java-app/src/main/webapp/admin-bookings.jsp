<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.RoomBooking" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Room Bookings | CampusStay</title>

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

            <a href="admin-bookings" class="active">Room Bookings</a>

            <a href="admin-fees">Fee Management</a>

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

                <h1>Room Bookings</h1>

                <p>View student hostel room booking details.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Booking Records</h2>

            <p>
                This page displays student room bookings with room number,
                room type, booking date and booking status.
            </p>

        </section>

        <section class="admin-panel">

            <h2>All Room Bookings</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>Booking ID</th>

                            <th>Student Name</th>

                            <th>Room Number</th>

                            <th>Room Type</th>

                            <th>Booking Date</th>

                            <th>Status</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<RoomBooking> bookings =
                                (List<RoomBooking>) request.getAttribute("bookings");

                        if (bookings != null && !bookings.isEmpty()) {

                            for (RoomBooking booking : bookings) {
                    %>

                        <tr>

                            <td><%= booking.getBookingId() %></td>

                            <td><%= booking.getStudentName() %></td>

                            <td><%= booking.getRoomNumber() %></td>

                            <td><%= booking.getRoomType() %></td>

                            <td><%= booking.getBookingDate() %></td>

                            <td><%= booking.getBookingStatus() %></td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="6" style="text-align: center;">
                                No room bookings found.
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
