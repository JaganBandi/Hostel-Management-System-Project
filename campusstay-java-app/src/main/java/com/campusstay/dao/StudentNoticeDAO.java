package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminNotice;

public class StudentNoticeDAO {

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
}
