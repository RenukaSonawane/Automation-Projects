package GenericPackage;

import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;
public class Flibrary {
	
public String readPropertyData(String prop_path,String key) throws IOException
{
	
	FileInputStream fis= new FileInputStream(prop_path);
	Properties prop = new Properties();
	prop.load(fis);
	String data = prop.getProperty(key);
	return data;
	}
public String readExcelData(String Excelfile_Path,String sheet_name,int rowno,int cellno) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream(Excelfile_Path);
	Workbook workbook = WorkbookFactory.create(fis);
	Sheet sheet=workbook.getSheet(sheet_name);
	Row row = sheet.getRow(rowno);
	Cell cell = row.getCell(cellno);
	String data = cell.getStringCellValue();
	
	return data;
	}
}
