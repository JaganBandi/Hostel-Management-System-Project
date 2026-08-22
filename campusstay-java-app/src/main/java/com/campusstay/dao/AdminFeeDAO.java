package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminFee;

public class AdminFeeDAO {

    public List<AdminFee> getAllFees() {

        List<AdminFee> fees = new ArrayList<>();

        String sql =
                "SELECT f.fee_id, f.student_id, s.full_name, " +
                "f.fee_type, f.amount, f.payment_status, f.payment_date " +
                "FROM fees f " +
                "INNER JOIN students s ON f.student_id = s.student_id " +
                "ORDER BY f.fee_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminFee fee = new AdminFee();

                fee.setFeeId(resultSet.getInt("fee_id"));
                fee.setStudentId(resultSet.getInt("student_id"));
                fee.setStudentName(resultSet.getString("full_name"));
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

    public boolean updatePaymentStatus(int feeId, String paymentStatus) {

        boolean updated = false;

        String sql;

        if ("PAID".equalsIgnoreCase(paymentStatus)) {

            sql =
                    "UPDATE fees " +
                    "SET payment_status = ?, payment_date = CURDATE() " +
                    "WHERE fee_id = ?";

        } else {

            sql =
                    "UPDATE fees " +
                    "SET payment_status = ?, payment_date = NULL " +
                    "WHERE fee_id = ?";
        }

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, paymentStatus);
            preparedStatement.setInt(2, feeId);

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
}
