package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.campusstay.db.DBConnection;
import com.campusstay.model.Student;

public class StudentProfileDAO {

    public Student getStudentProfile(int userId) {

        Student student = null;

        String sql =
                "SELECT student_id, user_id, full_name, father_name, mother_name, " +
                "date_of_birth, email, mobile, gender, aadhaar_number, course, address, " +
                "college_name, academic_year, student_code, preferred_room_type, " +
                "preferred_floor, joining_date " +
                "FROM students " +
                "WHERE user_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                student = new Student();

                student.setStudentId(resultSet.getInt("student_id"));
                student.setUserId(resultSet.getInt("user_id"));

                student.setFullName(resultSet.getString("full_name"));
                student.setFatherName(resultSet.getString("father_name"));
                student.setMotherName(resultSet.getString("mother_name"));
                student.setDateOfBirth(resultSet.getString("date_of_birth"));

                student.setEmail(resultSet.getString("email"));
                student.setMobile(resultSet.getString("mobile"));
                student.setGender(resultSet.getString("gender"));
                student.setAadhaarNumber(resultSet.getString("aadhaar_number"));

                student.setCourse(resultSet.getString("course"));
                student.setAddress(resultSet.getString("address"));
                student.setCollegeName(resultSet.getString("college_name"));
                student.setAcademicYear(resultSet.getString("academic_year"));
                student.setStudentCode(resultSet.getString("student_code"));

                student.setPreferredRoomType(resultSet.getString("preferred_room_type"));
                student.setPreferredFloor(resultSet.getString("preferred_floor"));
                student.setJoiningDate(resultSet.getString("joining_date"));
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return student;
    }
}
