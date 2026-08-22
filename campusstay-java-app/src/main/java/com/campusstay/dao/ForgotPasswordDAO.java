package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.campusstay.db.DBConnection;

public class ForgotPasswordDAO {

    public boolean resetPassword(String username,
                                 String email,
                                 String newPassword) {

        boolean updated = false;

        String checkSql =
                "SELECT u.user_id " +
                "FROM users u " +
                "JOIN students s ON u.user_id = s.user_id " +
                "WHERE u.username = ? AND s.email = ?";

        String updateSql =
                "UPDATE users SET password = ? WHERE username = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement checkStatement =
                    connection.prepareStatement(checkSql);

            checkStatement.setString(1, username);
            checkStatement.setString(2, email);

            ResultSet resultSet =
                    checkStatement.executeQuery();

            if (resultSet.next()) {

                PreparedStatement updateStatement =
                        connection.prepareStatement(updateSql);

                updateStatement.setString(1, newPassword);
                updateStatement.setString(2, username);

                int rows =
                        updateStatement.executeUpdate();

                if (rows > 0) {
                    updated = true;
                }

                updateStatement.close();
            }

            resultSet.close();
            checkStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updated;
    }
}
