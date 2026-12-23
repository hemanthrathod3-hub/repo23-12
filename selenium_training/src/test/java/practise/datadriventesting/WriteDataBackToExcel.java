package practise.datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.google.common.collect.Table.Cell;

public class WriteDataBackToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\testscriptdata.xlsx.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		Row row =sh.getRow(1);
		
		org.apache.poi.ss.usermodel.Cell cel = row.createCell(3);
        cel.setCellType(CellType.STRING);
        cel.setCellValue("Fail");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\testscriptdata.xlsx.xlsx");
        wb.write(fos);
        wb.close();
		System.out.println("=== Executed Successfully ===");
		}

}
