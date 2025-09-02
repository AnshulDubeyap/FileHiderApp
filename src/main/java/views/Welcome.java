package views;

import dao.UserDAO;
import model.User;
import service.SendOTPService;
import service.UserService;
import service.generateOTP;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class Welcome {

	public void welcomeScreen() throws SQLException {

		// Using bufferReader for taking inputs
		BufferedReader br = new BufferedReader(new java.io.InputStreamReader(System.in));

		System.out.println("Welcome to the file Hider Application \uD83D\uDCC2");

		System.out.println("Press 1 to login");

		System.out.println("Press 2 to Signup");

		System.out.println("Press 0 to Exit");

		int choice = 0;

		try {
			choice = Integer.parseInt(br.readLine());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}

		// apply switch to choice
		switch (choice) {
			case 1 -> login();

			case 2 -> signUp();

			case 0 -> System.exit(0);
		}
	}

	private void signUp() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the name");
		String name = sc.nextLine();

		System.out.println("Enter the email");
		String email = sc.nextLine();

		try {
			// verify the email

			// generate the OTP
			String genOTP = generateOTP.getOTP();

			// send the OTP
			SendOTPService.sendOTP(email, genOTP);

			//Verify the OTP
			System.out.println("Enter the OTP");

			String OTP = sc.nextLine();

			if (OTP.equals(genOTP)) {
				// generate a new user
				User user = new User(name, email); // fixed order

				// save the user
				int response = UserService.saveUser(user);

				switch (response) {
					case 1 -> System.out.println("\uD83C\uDF89 User Registered"); // fixed meaning
					case 0 -> System.out.println("*** ⚠\uFE0F User already Exists***");
				}
			} else {
				System.out.println("*** ❌ Wrong OTP***");
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private void login() {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter email for login");

		// read the email
		String email = sc.nextLine();

		try {
			if (UserDAO.isExist(email)) {
				// generate the OTP
				String genOTP = generateOTP.getOTP();

				// send the OTP
				SendOTPService.sendOTP(email, genOTP);

				//Verify the OTP
				System.out.println("Enter the OTP");

				String OTP = sc.nextLine();

				if (OTP.equals(genOTP)) {
					// make an object of UserView
					new UserView(email).Home();

					// Call the home method of UserView

				} else {
					System.out.println("***Wrong OTP***");
				}
			} else {
				System.out.println("***User Not Found***");
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
}
