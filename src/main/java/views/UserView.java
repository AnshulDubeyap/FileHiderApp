package views;

import dao.DataDAO;
import model.Data;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class UserView {
	private String email;

	public UserView(String email) {
		this.email = email;
	}

	public  void Home(){
		do {
			System.out.println(" \uD83D\uDC4B Welcome -- " + this.email);

			System.out.println("Press 1 to show hidden files ");

			System.out.println("Press 2 to hide a new File");

			System.out.println("Press 3 to unhide a file");

			System.out.println("Press 0 to exit");

			Scanner sc = new Scanner(System.in);

			int ch = Integer.parseInt(sc.nextLine());

			switch(ch){
				case 1 -> {

					List<Data> files = DataDAO.getAllFiles(this.email);
					System.out.println("ID - File Name");

					for(Data file : files){
						System.out.println(file.getId() + " " + file.getFilename());
					}
				}

				case 2 -> {

					System.out.println("Enter the file path");

					String path = sc.nextLine();

					File f = new File(path);

					Data file = new Data(0, f.getName(), path, this.email);

					DataDAO.hideFiles(file);
				}

				case 3 -> {}

				case 0 -> {}
			}
		}while (true);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
