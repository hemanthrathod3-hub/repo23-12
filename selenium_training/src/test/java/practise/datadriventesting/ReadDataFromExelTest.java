package practise.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExelTest {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//steps
		// 1. get the excel path location and java object of the physical excel file
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\testscriptdata.xlsx.xlsx");
		// 2. open workbook in read mode
		Workbook wb =WorkbookFactory.create(fis);
		// 3. get the control of the "org(sheet name in excel)" sheet
		Sheet sh = wb.getSheet("org");
        // 4. get the control of the 1st row
		Row row = sh.getRow(1);
		// 5. get the control of the 2nd cell and read the string data
		//Cell cel = row.getCell(2);
		//String data = cel.getStringCellValue();
		String data = row.getCell(2).getStringCellValue();
		System.out.println(data);
		// 6. close the workbook
		wb.close();
		
}

}
