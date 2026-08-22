<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.campusstay.model.Student" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Profile | CampusStay</title>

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

<section class="profile-section">

    <h2>Student Profile</h2>

    <p class="profile-subtitle">
        View your registration and hostel details.
    </p>

    <%
        Student student =
                (Student) request.getAttribute("student");

        if (student != null) {
    %>

    <div class="student-profile-container">

        <div class="profile-info-box">

            <h3>👤 Personal Information</h3>

            <div class="profile-row">
                <span>Student ID</span>
                <p><%= student.getStudentId() %></p>
            </div>

            <div class="profile-row">
                <span>Full Name</span>
                <p><%= student.getFullName() %></p>
            </div>

            <div class="profile-row">
                <span>Father Name</span>
                <p><%= student.getFatherName() %></p>
            </div>

            <div class="profile-row">
                <span>Mother Name</span>
                <p><%= student.getMotherName() %></p>
            </div>

            <div class="profile-row">
                <span>Date of Birth</span>
                <p><%= student.getDateOfBirth() %></p>
            </div>

            <div class="profile-row">
                <span>Gender</span>
                <p><%= student.getGender() %></p>
            </div>

            <div class="profile-row">
                <span>Aadhaar Number</span>
                <p><%= student.getAadhaarNumber() %></p>
            </div>

        </div>

        <div class="profile-info-box">

            <h3>📞 Contact Information</h3>

            <div class="profile-row">
                <span>Mobile</span>
                <p><%= student.getMobile() %></p>
            </div>

            <div class="profile-row">
                <span>Email</span>
                <p><%= student.getEmail() %></p>
            </div>

            <div class="profile-row">
                <span>Address</span>
                <p><%= student.getAddress() %></p>
            </div>

        </div>

        <div class="profile-info-box">

            <h3>🎓 Academic Details</h3>

            <div class="profile-row">
                <span>College Name</span>
                <p><%= student.getCollegeName() %></p>
            </div>

            <div class="profile-row">
                <span>Course</span>
                <p><%= student.getCourse() %></p>
            </div>

            <div class="profile-row">
                <span>Academic Year</span>
                <p><%= student.getAcademicYear() %></p>
            </div>

            <div class="profile-row">
                <span>Student Code</span>
                <p><%= student.getStudentCode() %></p>
            </div>

        </div>

        <div class="profile-info-box">

            <h3>🏠 Hostel Details</h3>

            <div class="profile-row">
                <span>Preferred Room Type</span>
                <p><%= student.getPreferredRoomType() %></p>
            </div>

            <div class="profile-row">
                <span>Preferred Floor</span>
                <p><%= student.getPreferredFloor() %></p>
            </div>

            <div class="profile-row">
                <span>Joining Date</span>
                <p><%= student.getJoiningDate() %></p>
            </div>

        </div>

    </div>

    <%
        } else {
    %>

    <div class="student-profile-container">

        <div class="profile-info-box">

            <h3>No Profile Found</h3>

            <p>
                Student profile is not available. Please register first.
            </p>

        </div>

    </div>

    <%
        }
    %>

</section>

<footer>

    <p>© 2026 CampusStay | Student Hostel Management System</p>

</footer>

</body>

</html>
