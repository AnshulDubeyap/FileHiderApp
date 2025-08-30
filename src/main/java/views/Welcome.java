package views;

import java.io.BufferedReader;
import java.io.IOException;

public class Welcome {

	public void welcomeScreen(){

		// Using bufferReader for taking inputs
		BufferedReader br = new BufferedReader(new java.io.InputStreamReader(System.in));

		System.out.println("Welcome to the file Hider Application");

		System.out.println("Press 1 to login");

		System.out.println("Press 2 to Signup");

		System.out.println("Press 0 to Exit");

		int choice = 0;

		try{
			choice = Integer.parseInt(br.readLine());
		}catch (IOException e) {
			throw new RuntimeException(e);
		}

		// apply switch to choice
		switch (choice){
			case 1 -> login();

			case 2 -> signUp();

			case 0 -> System.exit(0);
		}



	}

	private void signUp() {
	}

	private void login() {
		
	}
}
