package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminMessMenu;

public class StudentMessMenuDAO {

    public List<AdminMessMenu> getAllMessMenus() {

        List<AdminMessMenu> messMenus = new ArrayList<>();

        String sql =
                "SELECT menu_id, day_of_week, breakfast, lunch, snacks, dinner, " +
                "updated_by, updated_at " +
                "FROM mess_menu " +
                "ORDER BY menu_id ASC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminMessMenu menu = new AdminMessMenu();

                menu.setMenuId(resultSet.getInt("menu_id"));
                menu.setDayOfWeek(resultSet.getString("day_of_week"));
                menu.setBreakfast(resultSet.getString("breakfast"));
                menu.setLunch(resultSet.getString("lunch"));
                menu.setSnacks(resultSet.getString("snacks"));
                menu.setDinner(resultSet.getString("dinner"));
                menu.setUpdatedBy(resultSet.getInt("updated_by"));
                menu.setUpdatedAt(resultSet.getString("updated_at"));

                messMenus.add(menu);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return messMenus;
    }
}
