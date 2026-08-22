package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminDashboardStats;

public class AdminDashboardDAO {

    public AdminDashboardStats getDashboardStats() {

        AdminDashboardStats stats = new AdminDashboardStats();

        stats.setTotalStudents(getCount("SELECT COUNT(*) FROM students"));

        stats.setTotalRooms(getCount("SELECT COUNT(*) FROM rooms"));

        stats.setAvailableRooms(
                getCount("SELECT COUNT(*) FROM rooms WHERE status = 'AVAILABLE'")
        );

        stats.setActiveBookings(
                getCount("SELECT COUNT(*) FROM room_booking WHERE booking_status = 'ACTIVE'")
        );

        stats.setPendingFees(
                getCount("SELECT COUNT(*) FROM fees WHERE payment_status = 'PENDING'")
        );

        stats.setPendingComplaints(
                getCount("SELECT COUNT(*) FROM complaints WHERE complaint_status = 'PENDING'")
        );

        stats.setPendingLeaveRequests(
                getCount("SELECT COUNT(*) FROM leave_requests WHERE approval_status = 'PENDING'")
        );

        return stats;
    }

    private int getCount(String sql) {

        int count = 0;

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return count;
    }
}
