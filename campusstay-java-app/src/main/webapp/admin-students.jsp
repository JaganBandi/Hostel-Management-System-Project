<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminStudent" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Manage Students | CampusStay</title>

    <link rel="stylesheet" href="css/index.css">

</head>

<body class="admin-body">

<div class="admin-wrapper">

    <aside class="admin-sidebar">

        <h2>CampusStay</h2>

        <p>Admin Panel</p>

        <nav class="admin-menu">

            <a href="admin-dashboard">Dashboard</a>

            <a href="admin-students" class="active">Manage Students</a>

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

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Manage Students</h1>

                <p>View and manage registered student records.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Student Records</h2>

            <p>
                Registered students will appear here after successful student registration.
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

            <h2>All Students</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>Student ID</th>

                            <th>Username</th>

                            <th>Full Name</th>

                            <th>Email</th>

                            <th>Mobile</th>

                            <th>Gender</th>

                            <th>Course</th>

                            <th>Address</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminStudent> students =
                                (List<AdminStudent>) request.getAttribute("students");

                        if (students != null && !students.isEmpty()) {

                            for (AdminStudent student : students) {
                    %>

                        <tr>

                            <td><%= student.getStudentId() %></td>

                            <td><%= student.getUsername() %></td>

                            <td><%= student.getFullName() %></td>

                            <td><%= student.getEmail() %></td>

                            <td><%= student.getMobile() %></td>

                            <td><%= student.getGender() %></td>

                            <td><%= student.getCourse() %></td>

                            <td><%= student.getAddress() %></td>

                            <td>

                                <form action="admin-students"
                                      method="post"
                                      onsubmit="return confirm('Are you sure you want to delete this student?');">

                                    <input type="hidden" name="action" value="delete">

                                    <input type="hidden" name="studentId"
                                           value="<%= student.getStudentId() %>">

                                    <button type="submit" class="admin-delete-btn">
                                        Delete
                                    </button>

                                </form>

                            </td>

                        </tr>

                    <%
                            }

                        } else {
                    %>

                        <tr>

                            <td colspan="9" style="text-align: center;">
                                No students found.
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
