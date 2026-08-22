package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminRoom;

public class AdminRoomDAO {

    public List<AdminRoom> getAllRooms() {

        List<AdminRoom> rooms = new ArrayList<>();

        String sql =
                "SELECT room_id, room_number, room_type, floor_number, " +
                "total_beds, available_beds, status " +
                "FROM rooms " +
                "ORDER BY room_id ASC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminRoom room = new AdminRoom();

                room.setRoomId(resultSet.getInt("room_id"));
                room.setRoomNumber(resultSet.getString("room_number"));
                room.setRoomType(resultSet.getString("room_type"));
                room.setFloorNumber(resultSet.getString("floor_number"));
                room.setTotalBeds(resultSet.getInt("total_beds"));
                room.setAvailableBeds(resultSet.getInt("available_beds"));
                room.setStatus(resultSet.getString("status"));

                rooms.add(room);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return rooms;
    }
}
