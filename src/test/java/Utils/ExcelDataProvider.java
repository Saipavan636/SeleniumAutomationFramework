package Utils;

public class ExcelDataProvider {

	public static void main(String[] args) {
		
		
	String path = "C:\\Users\\saipavan.emmadi\\eclipse-workspace\\SeleniumFramework\\Excel\\data.xlsx";
		
		testdata(path,"sheet1");
	}
	public static void testdata(String path, String sheet)
	{
		int rowcount=Excelutils.getRowcount();
		 int colcount=Excelutils.getColcount();
		 
		 for(int i=1;i<rowcount;i++)
		 {
			 for(int j=0;j<colcount;j++)
			 {
				 String celldata= Excelutils.getcelldataString(i, j);
				 System.out.print(celldata);
			 }
			System.out.println();
		 }
		 
	}
}
