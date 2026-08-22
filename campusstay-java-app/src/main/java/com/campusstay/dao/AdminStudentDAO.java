package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminStudent;

public class AdminStudentDAO {

    public List<AdminStudent> getAllStudents() {

        List<AdminStudent> students = new ArrayList<>();

        String sql =
                "SELECT s.student_id, s.user_id, u.username, " +
                "s.full_name, s.email, s.mobile, s.gender, s.course, s.address " +
                "FROM students s " +
                "INNER JOIN users u ON s.user_id = u.user_id " +
                "ORDER BY s.student_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminStudent student = new AdminStudent();

                student.setStudentId(resultSet.getInt("student_id"));
                student.setUserId(resultSet.getInt("user_id"));
                student.setUsername(resultSet.getString("username"));
                student.setFullName(resultSet.getString("full_name"));
                student.setEmail(resultSet.getString("email"));
                student.setMobile(resultSet.getString("mobile"));
                student.setGender(resultSet.getString("gender"));
                student.setCourse(resultSet.getString("course"));
                student.setAddress(resultSet.getString("address"));

                students.add(student);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return students;
    }

    public boolean deleteStudent(int studentId) {

        boolean deleted = false;

        try {

            Connection connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            int userId = getUserIdByStudentId(connection, studentId);

            restoreRoomAvailability(connection, studentId);

            deleteFromTable(connection, "fees", "student_id", studentId);

            deleteFromTable(connection, "complaints", "student_id", studentId);

            deleteFromTable(connection, "leave_requests", "student_id", studentId);

            deleteFromTable(connection, "room_booking", "student_id", studentId);

            deleteFromTable(connection, "students", "student_id", studentId);

            if (userId > 0) {
                deleteFromTable(connection, "users", "user_id", userId);
            }

            connection.commit();

            deleted = true;

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return deleted;
    }

    private int getUserIdByStudentId(Connection connection, int studentId) {

        int userId = 0;

        String sql = "SELECT user_id FROM students WHERE student_id = ?";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                userId = resultSet.getInt("user_id");
            }

            resultSet.close();
            preparedStatement.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return userId;
    }

    private void restoreRoomAvailability(Connection connection, int studentId) {

        String findRoomSql =
                "SELECT room_id FROM room_booking " +
                "WHERE student_id = ? AND booking_status = 'ACTIVE'";

        String updateRoomSql =
                "UPDATE rooms " +
                "SET available_beds = LEAST(available_beds + 1, total_beds), " +
                "status = 'AVAILABLE' " +
                "WHERE room_id = ?";

        try {

            PreparedStatement findStatement =
                    connection.prepareStatement(findRoomSql);

            findStatement.setInt(1, studentId);

            ResultSet resultSet = findStatement.executeQuery();

            while (resultSet.next()) {

                int roomId = resultSet.getInt("room_id");

                PreparedStatement updateStatement =
                        connection.prepareStatement(updateRoomSql);

                updateStatement.setInt(1, roomId);

                updateStatement.executeUpdate();

                updateStatement.close();
            }

            resultSet.close();
            findStatement.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    private void deleteFromTable(Connection connection,
                                 String tableName,
                                 String columnName,
                                 int id) {

        String sql =
                "DELETE FROM " + tableName +
                " WHERE " + columnName + " = ?";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, id);

            preparedStatement.executeUpdate();

            preparedStatement.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
