<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminMessMenu" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mess Menu | CampusStay</title>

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

        <a href="fee-details">Fees</a>

        <a href="mess-menu">Mess Menu</a>

        <a href="logout">Logout</a>

    </nav>

</header>

<section class="register-page">

    <h2>Mess Menu</h2>

    <p class="register-subtitle">
        View weekly hostel mess menu.
    </p>

    <div class="admin-table-wrapper">

        <table class="admin-table">

            <thead>

                <tr>

                    <th>Day</th>

                    <th>Breakfast</th>

                    <th>Lunch</th>

                    <th>Snacks</th>

                    <th>Dinner</th>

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

                    <td><%= menu.getDayOfWeek() %></td>

                    <td><%= menu.getBreakfast() %></td>

                    <td><%= menu.getLunch() %></td>

                    <td><%= menu.getSnacks() %></td>

                    <td><%= menu.getDinner() %></td>

                </tr>

            <%
                    }

                } else {
            %>

                <tr>

                    <td colspan="5" style="text-align: center;">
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

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
