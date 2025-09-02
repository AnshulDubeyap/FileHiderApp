package dao;

import db.myConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

	//  First method checks if User exists
	public static boolean isExist(String email) throws SQLException {

		// get the connection
		Connection conn = myConnection.getConn();

		// make a query
		PreparedStatement ps = conn.prepareStatement("SELECT 1 FROM \"user\" WHERE email = ?");
		ps.setString(1, email);

		// executing the query saving the result in resultSet
		ResultSet rs = ps.executeQuery();

		return rs.next();
	}

	// Create a User if User doesn't exist
	public static int saveUser(User user) throws SQLException {

		// create a connection
		Connection conn = myConnection.getConn();

		// make a query
		PreparedStatement ps = conn.prepareStatement("INSERT INTO \"user\"(name, email) VALUES(?, ?)");

		ps.setString(1, user.getName());
		ps.setString(2, user.getEmail());

		// Execute the query and get the result set
		return ps.executeUpdate();
	}
}
