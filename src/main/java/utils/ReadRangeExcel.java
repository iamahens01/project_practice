package utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
public class ReadRangeExcel {
	
	
	public static List<String> getExcelData() throws Exception{
		List<String>data=new ArrayList<String>();
		FileInputStream file = new FileInputStream
				 ("C:\\Users\\Sneha.Saxena\\eclipse-workspace\\project_practice\\src\\main\\java\\resources\\ExcelRead.xlsx");
		Workbook book= new XSSFWorkbook(file);
		Sheet sheet= book.getSheetAt(0);
		Iterator<Row> rows=sheet.iterator();
		while(rows.hasNext()) {
			data.add(rows.next().getCell(0).toString());
		}
		return data;
	}
	
	public static void main(String[] args) throws Exception {
		System.out.println(getExcelData());
	}

}
