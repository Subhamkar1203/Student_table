package com.capgemini.delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteStudent {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/Studentdb";
        String user = "postgres";
        String password = "Subhamkar@1245";

        int studentId = 1235;
        String query = "DELETE FROM STUDENT WHERE STUDENTID = ?";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setInt(1, studentId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student with ID " + studentId + " deleted successfully.");
            } else {
                System.out.println("No student found with ID: " + studentId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}