package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminComplaint;

public class AdminComplaintDAO {

    public List<AdminComplaint> getAllComplaints() {

        List<AdminComplaint> complaints = new ArrayList<>();

        String sql =
                "SELECT c.complaint_id, c.student_id, s.full_name, " +
                "c.complaint_title, c.complaint_category, c.complaint_description, " +
                "c.complaint_status, c.complaint_date, c.resolved_at " +
                "FROM complaints c " +
                "JOIN students s ON c.student_id = s.student_id " +
                "ORDER BY c.complaint_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminComplaint complaint = new AdminComplaint();

                complaint.setComplaintId(resultSet.getInt("complaint_id"));
                complaint.setStudentId(resultSet.getInt("student_id"));
                complaint.setStudentName(resultSet.getString("full_name"));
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

    public boolean updateComplaintStatus(int complaintId,
                                         String complaintStatus) {

        boolean updated = false;

        String sql =
                "UPDATE complaints " +
                "SET complaint_status = ?, " +
                "resolved_at = CASE " +
                "WHEN ? = 'RESOLVED' THEN NOW() " +
                "ELSE NULL END " +
                "WHERE complaint_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, complaintStatus);
            preparedStatement.setString(2, complaintStatus);
            preparedStatement.setInt(3, complaintId);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                updated = true;
            }

            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updated;
    }

    public boolean deleteComplaint(int complaintId) {

        boolean deleted = false;

        String sql =
                "DELETE FROM complaints " +
                "WHERE complaint_id = ? " +
                "AND complaint_status = 'RESOLVED'";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, complaintId);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                deleted = true;
            }

            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return deleted;
    }
}
