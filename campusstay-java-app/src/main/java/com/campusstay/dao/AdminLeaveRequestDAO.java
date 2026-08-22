package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminLeaveRequest;

public class AdminLeaveRequestDAO {

    public List<AdminLeaveRequest> getAllLeaveRequests() {

        List<AdminLeaveRequest> leaveRequests = new ArrayList<>();

        String sql =
                "SELECT lr.leave_id, lr.student_id, s.full_name, " +
                "lr.leave_from, lr.leave_to, lr.reason, lr.destination, " +
                "lr.guardian_mobile, lr.request_date, lr.approval_status, " +
                "lr.approved_by " +
                "FROM leave_requests lr " +
                "INNER JOIN students s ON lr.student_id = s.student_id " +
                "ORDER BY lr.leave_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminLeaveRequest leaveRequest =
                        new AdminLeaveRequest();

                leaveRequest.setLeaveId(resultSet.getInt("leave_id"));
                leaveRequest.setStudentId(resultSet.getInt("student_id"));
                leaveRequest.setStudentName(resultSet.getString("full_name"));
                leaveRequest.setLeaveFrom(resultSet.getString("leave_from"));
                leaveRequest.setLeaveTo(resultSet.getString("leave_to"));
                leaveRequest.setReason(resultSet.getString("reason"));
                leaveRequest.setDestination(resultSet.getString("destination"));
                leaveRequest.setGuardianMobile(resultSet.getString("guardian_mobile"));
                leaveRequest.setRequestDate(resultSet.getString("request_date"));
                leaveRequest.setApprovalStatus(resultSet.getString("approval_status"));
                leaveRequest.setApprovedBy(resultSet.getInt("approved_by"));

                leaveRequests.add(leaveRequest);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return leaveRequests;
    }

    public boolean updateLeaveStatus(int leaveId,
                                     String approvalStatus,
                                     int approvedBy) {

        boolean updated = false;

        String sql =
                "UPDATE leave_requests " +
                "SET approval_status = ?, approved_by = ? " +
                "WHERE leave_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, approvalStatus);
            preparedStatement.setInt(2, approvedBy);
            preparedStatement.setInt(3, leaveId);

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

    public boolean deleteLeaveRequest(int leaveId) {

        boolean deleted = false;

        String sql =
                "DELETE FROM leave_requests " +
                "WHERE leave_id = ? " +
                "AND approval_status IN ('APPROVED', 'REJECTED')";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, leaveId);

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
