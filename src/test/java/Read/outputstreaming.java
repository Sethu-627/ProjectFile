package Read;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class outputstreaming {
public static void main (String[]args) throws IOException {
	File f = new File("C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\target\\Newplan.xlsx");
	FileOutputStream f1 = new FileOutputStream(f);
	HSSFWorkbook book = new HSSFWorkbook();
	HSSFSheet sheet = book.createSheet ("janbatch");
	HSSFRow row = sheet.createRow(0);
	HSSFCell cell = row.createCell(0);
	cell.setCellValue("tamil");
	book.write(f);
	
	
}
}
