<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminRoom" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Manage Rooms | CampusStay</title>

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

            <a href="admin-rooms" class="active">Manage Rooms</a>

            <a href="admin-bookings">Room Bookings</a>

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

                <h1>Manage Rooms</h1>

                <p>View hostel room availability and status.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Room Records</h2>

            <p>
                This page displays all hostel rooms, total beds,
                available beds and room status.
            </p>

        </section>

        <section class="admin-panel">

            <h2>All Rooms</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>Room ID</th>

                            <th>Room Number</th>

                            <th>Room Type</th>

                            <th>Floor Number</th>

                            <th>Total Beds</th>

                            <th>Available Beds</th>

                            <th>Status</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminRoom> rooms =
                                (List<AdminRoom>) request.getAttribute("rooms");

                        if (rooms != null && !rooms.isEmpty()) {

                            for (AdminRoom room : rooms) {
                    %>

                        <tr>

                            <td><%= room.getRoomId() %></td>

                            <td><%= room.getRoomNumber() %></td>

                            <td><%= room.getRoomType() %></td>

                            <td><%= room.getFloorNumber() %></td>

                            <td><%= room.getTotalBeds() %></td>

                            <td><%= room.getAvailableBeds() %></td>

                            <td><%= room.getStatus() %></td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="7" style="text-align: center;">
                                No rooms found.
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
