import views.Welcome;

import java.sql.SQLException;

public class Main {

	// This is an entry point of the project
	public static void main(String[] args) {

		// create a welcome object
		Welcome w = new Welcome();

		do{
			// call the welcome Screen
			try {
				w.welcomeScreen();
			} catch (SQLException e) {
				throw new RuntimeException(e);
			}
		}while (true);


	}
}
