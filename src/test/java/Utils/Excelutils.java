package Utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	static String path;
//	public Excelutils(String path2, String sheet2) {
//		Excelutils.path=path2;
//	}

	public static void main(String[] args) {
		//getRowcount();
		getcelldataString(0,0);
		getcelldataNumber(0,0);
	}

	public static int getRowcount()
	{
		int rowcount=0;

		try {
			path=System.getProperty("user.dir");
			 workbook=new XSSFWorkbook(path+"\\Excel\\data.xlsx");
			 sheet=workbook.getSheet("Sheet1");
			rowcount=sheet.getPhysicalNumberOfRows();
			System.out.println("no of rows : "+rowcount);

		} catch (IOException e) 
		{

			e.printStackTrace();
		}
		return rowcount;
	}
	
	public static int getColcount()
	{
		int colcount=0;

		try {
			path=System.getProperty("user.dir");
			 workbook=new XSSFWorkbook(path+"\\Excel\\data.xlsx");
			 sheet=workbook.getSheet("Sheet1");
			colcount=sheet.getPhysicalNumberOfRows();
			System.out.println("no of col : "+colcount);

		} catch (IOException e) 
		{

			e.printStackTrace();
		}
		return colcount;
	}
	
	public static String getcelldataString(int rowNum, int colNum)
	{
		
		String celldata=null;
		path=System.getProperty("user.dir");
		 try {
			workbook=new XSSFWorkbook(path+"\\Excel\\data.xlsx");
			 sheet=workbook.getSheet("Sheet1");
			 celldata=sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
			 System.out.println(celldata);
		}
		 catch (IOException e)
		 {
			
			e.printStackTrace();
		}
		return celldata;
	}
	
	public static double getcelldataNumber(int rowNum, int colNum)
	{
		double celldata=0;
		path=System.getProperty("user.dir");
		 try {
			workbook=new XSSFWorkbook(path+"\\Excel\\data.xlsx");
			 sheet=workbook.getSheet("Sheet1");
			 celldata=sheet.getRow(rowNum).getCell(colNum).getNumericCellValue();
			 System.out.println(celldata);
		}
		 catch (IOException e)
		 {
			
			e.printStackTrace();
		}
		return celldata;
		
	}
}
