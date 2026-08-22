package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminFee;

public class StudentFeeDAO {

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

    public List<AdminFee> getFeesByStudentId(int studentId) {

        List<AdminFee> fees = new ArrayList<>();

        String sql =
                "SELECT fee_id, student_id, fee_type, amount, " +
                "payment_status, payment_date " +
                "FROM fees " +
                "WHERE student_id = ? " +
                "ORDER BY fee_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminFee fee = new AdminFee();

                fee.setFeeId(resultSet.getInt("fee_id"));
                fee.setStudentId(resultSet.getInt("student_id"));
                fee.setFeeType(resultSet.getString("fee_type"));
                fee.setAmount(resultSet.getDouble("amount"));
                fee.setPaymentStatus(resultSet.getString("payment_status"));
                fee.setPaymentDate(resultSet.getString("payment_date"));

                fees.add(fee);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return fees;
    }
}
