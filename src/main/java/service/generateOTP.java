package service;

import java.util.Random;

public class generateOTP {

	// Method get Otp
	public static String getOTP(){
		Random random = new Random();
		int otp = random.nextInt(9999);
		return String.format("%06d", otp);
	}

}
