package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class myConnection {

	// Initialize the Connection object conn
	static public Connection conn;

	public static Connection getConn() {
		try {
			// Load the driver class (not strictly necessary but good practice)
			Class.forName("org.postgresql.Driver");

			// Get the connection from the driver manager
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5433/filehider", "postgres", "Anshul@667");

			System.out.println("Connection successful");

			// Return the connection object
			return conn;

		} catch (ClassNotFoundException e) {
			// Handle the case where the driver class is not found
			System.err.println("PostgreSQL JDBC Driver not found.");
			e.printStackTrace();
		} catch (SQLException e) {
			// Handle database connection errors
			System.err.println("SQL Exception: " + e.getMessage());
			e.printStackTrace();
		}
		// Return null if a connection could not be established
		return null;
	}




	public static void closeConn(){
		if( conn != null){
			try {
				conn.close();
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}
	}

}