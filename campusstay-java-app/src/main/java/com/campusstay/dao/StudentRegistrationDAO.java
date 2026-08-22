package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.campusstay.db.DBConnection;
import com.campusstay.model.Student;

public class StudentRegistrationDAO {

    public boolean registerStudent(Student student,
                                   String username,
                                   String password) {

        boolean registered = false;

        String userSql =
                "INSERT INTO users (username, password, role) " +
                "VALUES (?, ?, 'STUDENT')";

        String studentSql =
                "INSERT INTO students " +
                "(user_id, full_name, father_name, mother_name, date_of_birth, " +
                "email, mobile, gender, aadhaar_number, course, address, " +
                "college_name, academic_year, student_code, preferred_room_type, " +
                "preferred_floor, joining_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            PreparedStatement userStatement =
                    connection.prepareStatement(
                            userSql,
                            Statement.RETURN_GENERATED_KEYS
                    );

            userStatement.setString(1, username);
            userStatement.setString(2, password);

            int userRows = userStatement.executeUpdate();

            int userId = 0;

            if (userRows > 0) {

                ResultSet generatedKeys =
                        userStatement.getGeneratedKeys();

                if (generatedKeys.next()) {
                    userId = generatedKeys.getInt(1);
                }

                generatedKeys.close();
            }

            if (userId > 0) {

                PreparedStatement studentStatement =
                        connection.prepareStatement(studentSql);

                studentStatement.setInt(1, userId);
                studentStatement.setString(2, student.getFullName());
                studentStatement.setString(3, student.getFatherName());
                studentStatement.setString(4, student.getMotherName());
                studentStatement.setString(5, student.getDateOfBirth());
                studentStatement.setString(6, student.getEmail());
                studentStatement.setString(7, student.getMobile());
                studentStatement.setString(8, student.getGender());
                studentStatement.setString(9, student.getAadhaarNumber());
                studentStatement.setString(10, student.getCourse());
                studentStatement.setString(11, student.getAddress());
                studentStatement.setString(12, student.getCollegeName());
                studentStatement.setString(13, student.getAcademicYear());
                studentStatement.setString(14, student.getStudentCode());
                studentStatement.setString(15, student.getPreferredRoomType());
                studentStatement.setString(16, student.getPreferredFloor());
                studentStatement.setString(17, student.getJoiningDate());

                int studentRows = studentStatement.executeUpdate();

                if (studentRows > 0) {
                    connection.commit();
                    registered = true;
                } else {
                    connection.rollback();
                }

                studentStatement.close();

            } else {

                connection.rollback();
            }

            userStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return registered;
    }
}
