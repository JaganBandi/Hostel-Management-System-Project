package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminNotice;

public class AdminNoticeDAO {

    public List<AdminNotice> getAllNotices() {

        List<AdminNotice> notices = new ArrayList<>();

        String sql =
                "SELECT notice_id, notice_title, notice_description, notice_date " +
                "FROM notices " +
                "ORDER BY notice_date DESC, notice_id DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminNotice notice = new AdminNotice();

                notice.setNoticeId(resultSet.getInt("notice_id"));
                notice.setNoticeTitle(resultSet.getString("notice_title"));
                notice.setNoticeDescription(resultSet.getString("notice_description"));
                notice.setNoticeDate(resultSet.getString("notice_date"));

                notices.add(notice);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return notices;
    }

    public boolean addNotice(AdminNotice notice) {

        boolean added = false;

        String sql =
                "INSERT INTO notices " +
                "(notice_title, notice_description, notice_date) " +
                "VALUES (?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, notice.getNoticeTitle());
            preparedStatement.setString(2, notice.getNoticeDescription());
            preparedStatement.setString(3, notice.getNoticeDate());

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

    public boolean deleteNotice(int noticeId) {

        boolean deleted = false;

        String sql =
                "DELETE FROM notices " +
                "WHERE notice_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, noticeId);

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
