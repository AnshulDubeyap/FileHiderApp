package dao;

import db.myConnection;
import model.Data;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataDAO {

	// 📂 Method: Get all hidden files for a given email
	public static List<Data> getAllFiles(String email) {

		// Get DB connection
		Connection conn = myConnection.getConn();

		try {
			// SQL query: fetch only files belonging to this email
			PreparedStatement ps = conn.prepareStatement(
					"SELECT id, name, path FROM data WHERE email = ?"
			);

			ps.setString(1, email);

			// Run query
			ResultSet rs = ps.executeQuery();

			// Store result in a list
			List<Data> files = new ArrayList<>();

			while (rs.next()) {
				int id = rs.getInt("id");        // fetch id
				String name = rs.getString("name");  // fetch filename
				String path = rs.getString("path");  // fetch file path

				// Create a Data object and add to list
				files.add(new Data(id, name, path, email));
			}

			return files;

		} catch (SQLException e) {
			throw new RuntimeException("❌ Error fetching files: " + e.getMessage(), e);
		}
	}

	// 🔒 Method: Hide a file (save in DB + delete from disk)
	public static int hideFiles(Data file) {

		// Get DB connection
		Connection conn = myConnection.getConn();

		try {
			// SQL query: insert new file details into a table
			PreparedStatement ps = conn.prepareStatement(
					"INSERT INTO data (name, path, email, bin_data) VALUES (?, ?, ?, ?)"
			);

			ps.setString(1, file.getFilename());  // filename
			ps.setString(2, file.getPath());      // file path
			ps.setString(3, file.getEmail());     // email

			// Read the actual file contents to store in bin_data
			File f = new File(file.getPath());

			try (FileReader fr = new FileReader(f)) {
				// Store file data as a character stream
				ps.setCharacterStream(4, fr, (int) f.length());

				int ans = ps.executeUpdate();  // run insert

				// Delete a file from a disk (since it's hidden now)
				if (f.delete()) {
					System.out.println("🗑️ File deleted from disk after hiding.");
				} else {
					System.out.println("⚠️ Could not delete file from disk.");
				}

				return ans;
			}

		} catch (SQLException | IOException e) {
			throw new RuntimeException("❌ Error hiding file: " + e.getMessage(), e);
		}
	}
}
