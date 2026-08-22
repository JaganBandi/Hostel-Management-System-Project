package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.campusstay.db.DBConnection;

public class RoomBookingDAO {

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

    public boolean hasActiveBooking(int studentId) {

        boolean exists = false;

        String sql =
                "SELECT booking_id FROM room_booking " +
                "WHERE student_id = ? AND booking_status = 'ACTIVE'";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, studentId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                exists = true;
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    public boolean bookRoom(int studentId, int roomId) {

        boolean booked = false;

        String checkRoomSql =
                "SELECT room_number, room_type, room_rent, available_beds " +
                "FROM rooms " +
                "WHERE room_id = ? AND available_beds > 0";

        String bookingSql =
                "INSERT INTO room_booking " +
                "(student_id, room_id, booking_status) " +
                "VALUES (?, ?, 'ACTIVE')";

        String updateRoomSql =
                "UPDATE rooms " +
                "SET available_beds = available_beds - 1, " +
                "status = CASE " +
                "WHEN available_beds - 1 = 0 THEN 'FULL' " +
                "ELSE 'AVAILABLE' END " +
                "WHERE room_id = ?";

        String feeSql =
                "INSERT INTO fees " +
                "(student_id, fee_type, amount, payment_status, payment_date) " +
                "VALUES (?, ?, ?, 'PENDING', NULL)";

        try {

            Connection connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            PreparedStatement checkStatement =
                    connection.prepareStatement(checkRoomSql);

            checkStatement.setInt(1, roomId);

            ResultSet resultSet = checkStatement.executeQuery();

            if (resultSet.next()) {

                String roomNumber =
                        resultSet.getString("room_number");

                String roomType =
                        resultSet.getString("room_type");

                double roomRent =
                        resultSet.getDouble("room_rent");

                PreparedStatement bookingStatement =
                        connection.prepareStatement(bookingSql);

                bookingStatement.setInt(1, studentId);
                bookingStatement.setInt(2, roomId);

                int bookingRows =
                        bookingStatement.executeUpdate();

                PreparedStatement updateStatement =
                        connection.prepareStatement(updateRoomSql);

                updateStatement.setInt(1, roomId);

                int updateRows =
                        updateStatement.executeUpdate();

                PreparedStatement feeStatement =
                        connection.prepareStatement(feeSql);

                feeStatement.setInt(1, studentId);
                feeStatement.setString(
                        2,
                        "Room Rent - " + roomNumber + " - " + roomType
                );
                feeStatement.setDouble(3, roomRent);

                int feeRows =
                        feeStatement.executeUpdate();

                if (bookingRows > 0 && updateRows > 0 && feeRows > 0) {

                    connection.commit();
                    booked = true;

                } else {

                    connection.rollback();
                }

                bookingStatement.close();
                updateStatement.close();
                feeStatement.close();

            } else {

                connection.rollback();
            }

            resultSet.close();
            checkStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return booked;
    }
}
