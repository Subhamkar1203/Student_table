package com.capgemini.view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewTable {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/Studentdb";
        String user = "postgres";
        String password = "Subhamkar@1245";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            
            while (rs.next()) {
                System.out.println(
                        rs.getInt("StudentID") + " | " +
                        rs.getString("StudentName") + " | " +
                        rs.getInt("Age") + " | " +" | "+
                        rs.getString("EmailID")+" | " +rs.getLong("MobileNumber")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}