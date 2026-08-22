<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminMessMenu" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mess Menu Management | CampusStay</title>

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

            <a href="admin-bookings">Room Bookings</a>

            <a href="admin-fees">Fee Management</a>

            <a href="admin-complaints">Complaints</a>

            <a href="admin-leave-requests">Leave Requests</a>

            <a href="admin-notices">Notices</a>

            <a href="admin-mess-menu" class="active">Mess Menu</a>

            <a href="admin-emergency-contacts">Emergency Contacts</a>

            <a href="logout">Logout</a>

        </nav>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Mess Menu Management</h1>

                <p>Add, view and delete hostel mess menu records.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Weekly Mess Menu</h2>

            <p>
                Manage breakfast, lunch, snacks and dinner for each day.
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

            <h2>Add New Mess Menu</h2>

            <form class="admin-form" action="admin-mess-menu" method="post">

                <input type="hidden" name="action" value="add">

                <div class="admin-form-group">

                    <label>Day of Week</label>

                    <input
                        type="text"
                        name="dayOfWeek"
                        placeholder="Example: Monday"
                        required>

                </div>

                <div class="admin-form-group">

                    <label>Breakfast</label>

                    <input
                        type="text"
                        name="breakfast"
                        placeholder="Enter breakfast menu"
                        required>

                </div>

                <div class="admin-form-group">

                    <label>Lunch</label>

                    <input
                        type="text"
                        name="lunch"
                        placeholder="Enter lunch menu"
                        required>

                </div>

                <div class="admin-form-group">

                    <label>Snacks</label>

                    <input
                        type="text"
                        name="snacks"
                        placeholder="Enter snacks menu"
                        required>

                </div>

                <div class="admin-form-group">

                    <label>Dinner</label>

                    <input
                        type="text"
                        name="dinner"
                        placeholder="Enter dinner menu"
                        required>

                </div>

                <button type="submit" class="admin-submit-btn">
                    Add Menu
                </button>

            </form>

        </section>

        <section class="admin-panel" style="margin-top: 25px;">

            <h2>All Mess Menu Records</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>ID</th>

                            <th>Day</th>

                            <th>Breakfast</th>

                            <th>Lunch</th>

                            <th>Snacks</th>

                            <th>Dinner</th>

                            <th>Updated By</th>

                            <th>Updated At</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminMessMenu> messMenus =
                                (List<AdminMessMenu>) request.getAttribute("messMenus");

                        if (messMenus != null && !messMenus.isEmpty()) {

                            for (AdminMessMenu menu : messMenus) {
                    %>

                        <tr>

                            <td><%= menu.getMenuId() %></td>

                            <td><%= menu.getDayOfWeek() %></td>

                            <td><%= menu.getBreakfast() %></td>

                            <td><%= menu.getLunch() %></td>

                            <td><%= menu.getSnacks() %></td>

                            <td><%= menu.getDinner() %></td>

                            <td><%= menu.getUpdatedBy() %></td>

                            <td><%= menu.getUpdatedAt() %></td>

                            <td>

                                <form action="admin-mess-menu"
                                      method="post"
                                      onsubmit="return confirm('Are you sure you want to delete this menu?');">

                                    <input type="hidden" name="action" value="delete">

                                    <input type="hidden" name="menuId"
                                           value="<%= menu.getMenuId() %>">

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
                                No mess menu records found.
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
