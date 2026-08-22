<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Dashboard | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body class="admin-body">

<div class="admin-wrapper">

    <!-- Sidebar -->

    <aside class="admin-sidebar">

        <div class="admin-sidebar-header">

            <h2>CampusStay</h2>

            <p>Admin Panel</p>

        </div>

        <nav class="admin-menu">

            <a href="admin-dashboard" class="active">Dashboard</a>

            <a href="admin-students">Manage Students</a>

            <a href="admin-rooms">Manage Rooms</a>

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

    <!-- Main Content -->

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Admin Dashboard</h1>

                <p>Welcome to CampusStay hostel management admin panel.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <!-- Banner -->

        <section class="admin-banner">

            <h2>Hostel Overview</h2>

            <p>
                Manage students, rooms, bookings, fees, complaints,
                leave requests, notices, mess menu and emergency contacts.
            </p>

        </section>

        <!-- Dashboard Cards -->

        <section class="admin-stats">

            <div class="admin-stat-card">

                <h3>Total Students</h3>

                <p>${stats.totalStudents}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Total Rooms</h3>

                <p>${stats.totalRooms}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Available Rooms</h3>

                <p>${stats.availableRooms}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Active Bookings</h3>

                <p>${stats.activeBookings}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Pending Fees</h3>

                <p>${stats.pendingFees}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Pending Complaints</h3>

                <p>${stats.pendingComplaints}</p>

            </div>

            <div class="admin-stat-card">

                <h3>Pending Leave Requests</h3>

                <p>${stats.pendingLeaveRequests}</p>

            </div>

        </section>

        <!-- Admin Information Panels -->

        <section class="admin-grid-two">

            <div class="admin-panel">

                <h2>Admin Responsibilities</h2>

                <ul class="task-list">

                    <li>Check new student registrations.</li>

                    <li>Monitor available hostel rooms.</li>

                    <li>Review room booking requests.</li>

                    <li>Track pending student fees.</li>

                    <li>Resolve complaints and leave requests.</li>

                    <li>Update notices, mess menu and emergency contacts.</li>

                </ul>

            </div>

            <div class="admin-panel">

                <h2>Quick Status</h2>

                <p>
                    This dashboard gives a quick overview of the hostel system.
                    Use the sidebar menu to manage each module.
                </p>

                <p>
                    Current application mode:
                    <strong>Fresh CampusStay Setup</strong>
                </p>

            </div>

        </section>

    </main>

</div>

<script src="js/admin-dashboard.js"></script>

</body>

</html>
