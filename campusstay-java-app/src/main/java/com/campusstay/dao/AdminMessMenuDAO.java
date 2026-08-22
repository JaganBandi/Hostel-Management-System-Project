package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminMessMenu;

public class AdminMessMenuDAO {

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

    public boolean addMessMenu(AdminMessMenu menu) {

        boolean added = false;

        String sql =
                "INSERT INTO mess_menu " +
                "(day_of_week, breakfast, lunch, snacks, dinner, updated_by) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, menu.getDayOfWeek());
            preparedStatement.setString(2, menu.getBreakfast());
            preparedStatement.setString(3, menu.getLunch());
            preparedStatement.setString(4, menu.getSnacks());
            preparedStatement.setString(5, menu.getDinner());
            preparedStatement.setInt(6, menu.getUpdatedBy());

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

    public boolean updateMessMenu(AdminMessMenu menu) {

        boolean updated = false;

        String sql =
                "UPDATE mess_menu " +
                "SET day_of_week = ?, breakfast = ?, lunch = ?, snacks = ?, " +
                "dinner = ?, updated_by = ? " +
                "WHERE menu_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, menu.getDayOfWeek());
            preparedStatement.setString(2, menu.getBreakfast());
            preparedStatement.setString(3, menu.getLunch());
            preparedStatement.setString(4, menu.getSnacks());
            preparedStatement.setString(5, menu.getDinner());
            preparedStatement.setInt(6, menu.getUpdatedBy());
            preparedStatement.setInt(7, menu.getMenuId());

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

    public boolean deleteMessMenu(int menuId) {

        boolean deleted = false;

        String sql =
                "DELETE FROM mess_menu " +
                "WHERE menu_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, menuId);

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
