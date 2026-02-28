package com.capgemini.update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateMobile {
    public static void main(String[] args) {
        
        String url = "jdbc:postgresql://localhost:5432/Studentdb";
        String user = "postgres";
        String password = "Subhamkar@1245";

        long targetPhone = 7439687971L;
        String newEmail = "updated.student@capgemini.com";

        String query = "UPDATE STUDENT SET emailid = ? WHERE MOBILENUMBER = ?";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, newEmail);
            pstmt.setLong(2, targetPhone);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Update successful: " + rowsAffected + " row(s) modified.");
            } else {
                System.out.println("No record found with mobile number: " + targetPhone);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}