package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminLeaveRequest;

public class StudentLeaveDAO {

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

    public boolean addLeaveRequest(int studentId,
                                   String leaveFrom,
                                   String leaveTo,
                                   String reason,
                                   String destination,
                                   String guardianMobile) {

        boolean added = false;

        String sql =
                "INSERT INTO leave_requests " +
                "(student_id, leave_from, leave_to, reason, destination, guardian_mobile, approval_status) " +
                "VALUES (?, ?, ?, ?, ?, ?, 'PENDING')";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);
            preparedStatement.setString(2, leaveFrom);
            preparedStatement.setString(3, leaveTo);
            preparedStatement.setString(4, reason);
            preparedStatement.setString(5, destination);
            preparedStatement.setString(6, guardianMobile);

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

    public List<AdminLeaveRequest> getLeaveRequestsByStudentId(int studentId) {

        List<AdminLeaveRequest> leaveRequests = new ArrayList<>();

        String sql =
                "SELECT leave_id, student_id, leave_from, leave_to, reason, " +
                "destination, guardian_mobile, request_date, approval_status, approved_by " +
                "FROM leave_requests " +
                "WHERE student_id = ? " +
                "ORDER BY leave_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminLeaveRequest leaveRequest =
                        new AdminLeaveRequest();

                leaveRequest.setLeaveId(resultSet.getInt("leave_id"));
                leaveRequest.setStudentId(resultSet.getInt("student_id"));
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
}
