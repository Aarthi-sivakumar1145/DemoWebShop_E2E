package DWS_GeneralUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class propertyUtility {
	public String ReadDatafromPropertyUtility(String key) throws Throwable
	{
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\DWS.properties.txt");
		Properties pro = new Properties();
		pro.load(fis);
		
		String data = pro.getProperty(key);
		return data;
		
	}

}
