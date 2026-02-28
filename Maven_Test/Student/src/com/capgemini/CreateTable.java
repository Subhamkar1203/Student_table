package com.capgemini;

import java.sql.*;

public class CreateTable {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/Studentdb";
        String user = "postgres";
        String password = "Subhamkar@1245";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {

            System.out.println("Connection successful");

            String query = "CREATE TABLE IF NOT EXISTS STUDENT(" +
                           "STUDENTID INT PRIMARY KEY, " + 
                           "STUDENTNAME VARCHAR(100), " +
                           "AGE INT, " +"emailid varchar(100) CHECK (emailid LIKE '%@%'),"+
                           "MOBILENUMBER Bigint CHECK (MOBILENUMBER BETWEEN 1000000000 AND 9999999999));"; 
            statement.execute(query);
            System.out.println("Table Created successfully");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}