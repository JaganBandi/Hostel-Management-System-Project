package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.RoomBooking;

public class AdminRoomBookingDAO {

    public List<RoomBooking> getAllBookings() {

        List<RoomBooking> bookings = new ArrayList<>();

        String sql =
                "SELECT rb.booking_id, rb.student_id, rb.room_id, " +
                "s.full_name, r.room_number, r.room_type, " +
                "rb.booking_date, rb.booking_status " +
                "FROM room_booking rb " +
                "INNER JOIN students s ON rb.student_id = s.student_id " +
                "INNER JOIN rooms r ON rb.room_id = r.room_id " +
                "ORDER BY rb.booking_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                RoomBooking booking = new RoomBooking();

                booking.setBookingId(resultSet.getInt("booking_id"));
                booking.setStudentId(resultSet.getInt("student_id"));
                booking.setRoomId(resultSet.getInt("room_id"));
                booking.setStudentName(resultSet.getString("full_name"));
                booking.setRoomNumber(resultSet.getString("room_number"));
                booking.setRoomType(resultSet.getString("room_type"));
                booking.setBookingDate(resultSet.getString("booking_date"));
                booking.setBookingStatus(resultSet.getString("booking_status"));

                bookings.add(booking);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return bookings;
    }
}
