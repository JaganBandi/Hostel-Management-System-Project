package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminComplaint;

public class StudentComplaintDAO {

    public int getStudentIdByUserId(int userId) {

        int studentId = 0;

        String sql =
                "SELECT student_id FROM students WHERE user_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, userId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                studentId = resultSet.getInt("student_id");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return studentId;
    }

    public boolean addComplaint(int studentId,
                                String complaintCategory,
                                String complaintTitle,
                                String complaintDescription) {

        boolean added = false;

        String sql =
                "INSERT INTO complaints " +
                "(student_id, complaint_title, complaint_category, complaint_description, complaint_status) " +
                "VALUES (?, ?, ?, ?, 'PENDING')";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);
            preparedStatement.setString(2, complaintTitle);
            preparedStatement.setString(3, complaintCategory);
            preparedStatement.setString(4, complaintDescription);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                added = true;
            }

            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return added;
    }

    public List<AdminComplaint> getComplaintsByStudentId(int studentId) {

        List<AdminComplaint> complaints = new ArrayList<>();

        String sql =
                "SELECT complaint_id, student_id, complaint_title, complaint_category, " +
                "complaint_description, complaint_status, complaint_date, resolved_at " +
                "FROM complaints " +
                "WHERE student_id = ? " +
                "ORDER BY complaint_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminComplaint complaint = new AdminComplaint();

                complaint.setComplaintId(resultSet.getInt("complaint_id"));
                complaint.setStudentId(resultSet.getInt("student_id"));
                complaint.setComplaintTitle(resultSet.getString("complaint_title"));
                complaint.setComplaintCategory(resultSet.getString("complaint_category"));
                complaint.setComplaintDescription(resultSet.getString("complaint_description"));
                complaint.setComplaintStatus(resultSet.getString("complaint_status"));
                complaint.setComplaintDate(resultSet.getString("complaint_date"));
                complaint.setResolvedAt(resultSet.getString("resolved_at"));

                complaints.add(complaint);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return complaints;
    }
}
