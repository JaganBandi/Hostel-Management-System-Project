package com.campusstay.servlet;

import java.io.IOException;

import com.campusstay.dao.StudentRegistrationDAO;
import com.campusstay.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-register")
public class StudentRegistrationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentRegistrationDAO registrationDAO =
            new StudentRegistrationDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String fatherName = request.getParameter("fatherName");
        String motherName = request.getParameter("motherName");
        String dateOfBirth = request.getParameter("dateOfBirth");

        String gender = request.getParameter("gender");
        String aadhaarNumber = request.getParameter("aadhaarNumber");

        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        String collegeName = request.getParameter("collegeName");
        String course = request.getParameter("course");
        String academicYear = request.getParameter("academicYear");
        String studentCode = request.getParameter("studentCode");

        String preferredRoomType = request.getParameter("preferredRoomType");
        String preferredFloor = request.getParameter("preferredFloor");
        String joiningDate = request.getParameter("joiningDate");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (fullName == null || email == null || mobile == null ||
                username == null || password == null ||
                fullName.trim().isEmpty() ||
                email.trim().isEmpty() ||
                mobile.trim().isEmpty() ||
                username.trim().isEmpty() ||
                password.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/register.html?registration=missing"
            );

            return;
        }

        if (password.length() < 8) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/register.html?password=short"
            );

            return;
        }

        Student student = new Student();

        student.setFullName(fullName.trim());
        student.setFatherName(fatherName);
        student.setMotherName(motherName);
        student.setDateOfBirth(dateOfBirth);

        student.setGender(gender);
        student.setAadhaarNumber(aadhaarNumber);

        student.setMobile(mobile.trim());
        student.setEmail(email.trim());
        student.setAddress(address);

        student.setCollegeName(collegeName);
        student.setCourse(course);
        student.setAcademicYear(academicYear);
        student.setStudentCode(studentCode);

        student.setPreferredRoomType(preferredRoomType);
        student.setPreferredFloor(preferredFloor);
        student.setJoiningDate(joiningDate);

        boolean registered =
                registrationDAO.registerStudent(
                        student,
                        username.trim(),
                        password.trim()
                );

        if (registered) {

            response.sendRedirect(
                    request.getContextPath() +
                    "/index.html?registration=success"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath() +
                    "/register.html?registration=failed"
            );
        }
    }
}
