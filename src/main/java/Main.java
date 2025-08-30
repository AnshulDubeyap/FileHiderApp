import views.Welcome;

public class Main {

	// This is an entry point of the project
	public static void main(String[] args) {

		// create a welcome object
		Welcome w = new Welcome();

		do{
			// call the welcome Screen
			w.welcomeScreen();
		}while (true);


	}
}
