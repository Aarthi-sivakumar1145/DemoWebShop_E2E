package DWS_GeneralUtility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String ReadDataFromExcelFile(String Sheetname, int rowno, int cellno) throws Throwable
	{
		FileInputStream Excelfis = new FileInputStream("./src\\test\\resources\\DemoWebShopRegister_Details.xlsx");
		Workbook wb = WorkbookFactory.create(Excelfis);
		String data = wb.getSheet(Sheetname).getRow(rowno).getCell(cellno).getStringCellValue();
		wb.close();
		return data;
}
}
