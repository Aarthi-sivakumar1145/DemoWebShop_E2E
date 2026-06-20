package DWS_GeneralUtility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class checkoutDetails_ExcelUtility 
{
	
	public String ReadDataFromCartOutDetailsExcelFile(String Sheetname, int rowNo, int cellNo) throws Throwable
	{
		FileInputStream Excelfis = new FileInputStream("./src\\test\\resources\\DWS_checkout.xlsx");
		Workbook wb = WorkbookFactory.create(Excelfis);
		String data = wb.getSheet(Sheetname).getRow(rowNo).getCell(cellNo).getStringCellValue();
		wb.close();
		return data;
	}

}
