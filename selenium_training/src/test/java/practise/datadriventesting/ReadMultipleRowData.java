package practise.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleRowData {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\testscriptdata.xlsx.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		
		int rowcount =sh.getLastRowNum();
		for (int i =1; i<=rowcount ; i++) {
			Row row =sh.getRow(i);
			//Row row =sh.getRow(1);
			System.out.println(row.getCell(1));
		}
      wb.close();
	}

}
