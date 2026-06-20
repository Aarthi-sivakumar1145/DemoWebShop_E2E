package DWS_GeneralUtility;

import java.util.Random;

public class javaUtility {
	public int getRandomNumberForEmail()
	{
		Random random = new Random();
		int randomcount = random.nextInt(1000);
		return randomcount;
	}
	
	public long getTenDigitRandomNo()
	{
		Random random = new Random();
		long mobileno = random.nextLong(1000000000L);
		return mobileno;
	}

}
