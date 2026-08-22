package com.campusstay.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campusstay.db.DBConnection;
import com.campusstay.model.AdminEmergencyContact;

public class AdminEmergencyContactDAO {

    public List<AdminEmergencyContact> getAllEmergencyContacts() {

        List<AdminEmergencyContact> contacts = new ArrayList<>();

        String sql =
                "SELECT contact_id, contact_name, designation, " +
                "phone_number, email, availability " +
                "FROM emergency_contacts " +
                "ORDER BY contact_id ASC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                AdminEmergencyContact contact =
                        new AdminEmergencyContact();

                contact.setContactId(resultSet.getInt("contact_id"));
                contact.setContactName(resultSet.getString("contact_name"));
                contact.setDesignation(resultSet.getString("designation"));
                contact.setPhoneNumber(resultSet.getString("phone_number"));
                contact.setEmail(resultSet.getString("email"));
                contact.setAvailability(resultSet.getString("availability"));

                contacts.add(contact);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return contacts;
    }

    public boolean addEmergencyContact(AdminEmergencyContact contact) {

        boolean added = false;

        String sql =
                "INSERT INTO emergency_contacts " +
                "(contact_name, designation, phone_number, email, availability) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, contact.getContactName());
            preparedStatement.setString(2, contact.getDesignation());
            preparedStatement.setString(3, contact.getPhoneNumber());
            preparedStatement.setString(4, contact.getEmail());
            preparedStatement.setString(5, contact.getAvailability());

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

    public boolean updateEmergencyContact(AdminEmergencyContact contact) {

        boolean updated = false;

        String sql =
                "UPDATE emergency_contacts " +
                "SET contact_name = ?, designation = ?, phone_number = ?, " +
                "email = ?, availability = ? " +
                "WHERE contact_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, contact.getContactName());
            preparedStatement.setString(2, contact.getDesignation());
            preparedStatement.setString(3, contact.getPhoneNumber());
            preparedStatement.setString(4, contact.getEmail());
            preparedStatement.setString(5, contact.getAvailability());
            preparedStatement.setInt(6, contact.getContactId());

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

    public boolean deleteEmergencyContact(int contactId) {

        boolean deleted = false;

        String sql =
                "DELETE FROM emergency_contacts " +
                "WHERE contact_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, contactId);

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
