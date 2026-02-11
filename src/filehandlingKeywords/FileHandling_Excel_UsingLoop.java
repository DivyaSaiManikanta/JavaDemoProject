package filehandlingKeywords;



	import java.io.FileInputStream;

	import org.apache.poi.ss.usermodel.CellType;
	import org.apache.poi.xssf.usermodel.XSSFCell;
	import org.apache.poi.xssf.usermodel.XSSFRow;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class FileHandling_Excel_UsingLoop 
	{
		
		public static void readexcelfile() throws Exception 
		{
			
			FileInputStream fis = new FileInputStream("./MyFiles/data1.xlsx");
			
			XSSFWorkbook wb = new XSSFWorkbook(fis);
			
			XSSFSheet sheet1 = wb.getSheet("sh1");
			
			int nr = sheet1.getPhysicalNumberOfRows();
			//System.out.println(nr);  //4
			
			//this is for row only
			for(int i=0; i<nr; i++)  //i=0, 0<4, i=1, 1<4, i=2, 2<4, i=3, 3<4, i=4, 4<4
			{
				XSSFRow row = sheet1.getRow(i);  //i=0, i=1, i=2, i=3
				
				int nc = row.getPhysicalNumberOfCells();
				//System.out.println(nc);
				
				//this is for column only
				
				for(int j=0; j<nc; j++)
				{
					XSSFCell col = row.getCell(j);  //j=0
					
					if(col.getCellType() == CellType.STRING)
					{
						System.out.print(col.getStringCellValue() + "     ");
					}
					
					else if(col.getCellType() == CellType.NUMERIC)
					{
						System.out.print(col.getNumericCellValue() + "     ");
					}
					
					else if(col.getCellType() == CellType.BOOLEAN)
					{
						System.out.print(col.getBooleanCellValue() + "     ");
					}
					
					else
					{
						System.out.print(col.getDateCellValue() + "     ");
					}
					
				}
				
				System.out.println();
				
			}
			
			/*
			
			//First row
			
			XSSFRow row1 = sheet1.getRow(0);  //row number 1
			
			XSSFCell col1 = row1.getCell(0);  //column number 1
			System.out.print(col1.getStringCellValue() + "     ");
			
					
			XSSFCell col2 = row1.getCell(1);  //column number 1
			System.out.print(col2.getStringCellValue() + "     ");
			
			System.out.println();
			
			//second row
			
			XSSFRow row2 = sheet1.getRow(1);  //row number 2
			
			XSSFCell col21 = row2.getCell(0);  //column number 1
			System.out.print(col21.getStringCellValue() + "     ");
			
			XSSFCell col22 = row2.getCell(1);  //column number 1
			System.out.print(col22.getStringCellValue() + "     ");
			
			XSSFCell col23 = row2.getCell(2);  //column number 1
			System.out.print(col23.getStringCellValue() + "     ");
			
			System.out.println();
			
			*/
			
		}
		
		
		public static void main(String[] args) throws Exception 
		{
		
			readexcelfile();
			
			
			
		}
		
	}


