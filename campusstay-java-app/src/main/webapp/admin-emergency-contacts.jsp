<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.campusstay.model.AdminEmergencyContact" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Emergency Contacts | CampusStay</title>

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

            <a href="admin-mess-menu">Mess Menu</a>

            <a href="admin-emergency-contacts" class="active">Emergency Contacts</a>

            <a href="logout">Logout</a>

        </nav>

    </aside>

    <main class="admin-main">

        <div class="admin-topbar">

            <div>

                <h1>Emergency Contacts</h1>

                <p>Add, update and manage emergency contact details.</p>

            </div>

            <div class="admin-badge">
                ADMIN
            </div>

        </div>

        <section class="admin-banner">

            <h2>Emergency Contact Records</h2>

            <p>
                Manage hostel emergency contacts like warden,
                security office and hostel office.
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

            <h2>Add New Emergency Contact</h2>

            <form class="admin-form" action="admin-emergency-contacts" method="post">

                <input type="hidden" name="action" value="add">

                <div class="admin-form-group">

                    <label>Contact Name</label>

                    <input type="text" name="contactName" required>

                </div>

                <div class="admin-form-group">

                    <label>Designation</label>

                    <input type="text" name="designation" required>

                </div>

                <div class="admin-form-group">

                    <label>Phone Number</label>

                    <input type="text" name="phoneNumber" required>

                </div>

                <div class="admin-form-group">

                    <label>Email</label>

                    <input type="email" name="email" required>

                </div>

                <div class="admin-form-group">

                    <label>Availability</label>

                    <input type="text" name="availability" required>

                </div>

                <button type="submit" class="admin-submit-btn">
                    Add Contact
                </button>

            </form>

        </section>

        <section class="admin-panel" style="margin-top: 25px;">

            <h2>All Emergency Contacts</h2>

            <div class="admin-table-wrapper">

                <table class="admin-table">

                    <thead>

                        <tr>

                            <th>ID</th>

                            <th>Contact Name</th>

                            <th>Designation</th>

                            <th>Phone Number</th>

                            <th>Email</th>

                            <th>Availability</th>

                            <th>Action</th>

                        </tr>

                    </thead>

                    <tbody>

                    <%
                        List<AdminEmergencyContact> contacts =
                                (List<AdminEmergencyContact>) request.getAttribute("contacts");

                        if (contacts != null && !contacts.isEmpty()) {

                            for (AdminEmergencyContact contact : contacts) {
                    %>

                        <tr>

                            <form action="admin-emergency-contacts" method="post">

                                <input type="hidden" name="action" value="update">

                                <input type="hidden" name="contactId"
                                       value="<%= contact.getContactId() %>">

                                <td><%= contact.getContactId() %></td>

                                <td>
                                    <input type="text"
                                           name="contactName"
                                           value="<%= contact.getContactName() %>"
                                           required>
                                </td>

                                <td>
                                    <input type="text"
                                           name="designation"
                                           value="<%= contact.getDesignation() %>"
                                           required>
                                </td>

                                <td>
                                    <input type="text"
                                           name="phoneNumber"
                                           value="<%= contact.getPhoneNumber() %>"
                                           required>
                                </td>

                                <td>
                                    <input type="email"
                                           name="email"
                                           value="<%= contact.getEmail() %>"
                                           required>
                                </td>

                                <td>
                                    <input type="text"
                                           name="availability"
                                           value="<%= contact.getAvailability() %>"
                                           required>
                                </td>

                                <td>

                                    <button type="submit" class="admin-submit-btn">
                                        Update
                                    </button>

                            </form>

                                    <form action="admin-emergency-contacts"
                                          method="post"
                                          onsubmit="return confirm('Are you sure you want to delete this contact?');">

                                        <input type="hidden" name="action" value="delete">

                                        <input type="hidden" name="contactId"
                                               value="<%= contact.getContactId() %>">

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

                            <td colspan="7" style="text-align: center;">
                                No emergency contacts found.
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
