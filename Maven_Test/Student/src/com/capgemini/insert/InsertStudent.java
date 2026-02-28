package com.capgemini.insert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertStudent {
	public static void main(String[] args) throws SQLException {

		String url = "jdbc:postgresql://localhost:5432/Studentdb";
		String user = "postgres";
		String password = "Subhamkar@1245";
		String insertQuery = "INSERT INTO student (Studentid, studentname, age, emailid,mobilenumber) VALUES (?,?, ?, ?, ?)";

		try {
			Connection connection = DriverManager.getConnection(url, user, password);

			PreparedStatement ps = connection.prepareStatement(insertQuery);

			System.out.println("Connection Successfull");

			ps.setInt(1, 1234);
			ps.setString(2, "Subham");
			ps.setInt(3, 20);
			ps.setString(4, "subhamkar1203@gmail.com");
			ps.setLong(5, 7439687971L);
			ps.executeUpdate();

			ps.setInt(1, 1235);
			ps.setString(2, "Simantini");
			ps.setInt(3, 21);
			ps.setString(4, "Simatini@gmail.com");
			ps.setLong(5, 5468912581L);
			ps.executeUpdate();

			ps.setInt(1, 1236);
			ps.setString(2, "Ribhu");
			ps.setInt(3, 18);
			ps.setString(4, "Reebhu@gmail.com");
			ps.setLong(5, 879654135L);
			ps.executeUpdate();

			ps.setInt(1, 1237);
			ps.setString(2, "Anurag");
			ps.setInt(3, 25);
			ps.setString(4, "Anurag@gmail.com");
			ps.setLong(5, 7412589331L);
			ps.executeUpdate();

			ps.setInt(1, 1238);
			ps.setString(2, "Sumit");
			ps.setInt(3, 24);
			ps.setString(4, "Sumit@gmail.com");
			ps.setLong(5, 1547964423L);
			ps.executeUpdate();
			System.out.println();
			System.out.println("Insertion Successfull");
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}
}
