package filehandlingKeywords;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileHandling_Excel {

    public static void readexcelfile() throws Exception {

        // Path of the Excel file
        FileInputStream fis = new FileInputStream("./MyFiles/data1.xlsx");
        

        // Create Workbook
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        // We pass 'fis' (FileInputStream) to XSSFWorkbook because:
        // - FileInputStream opens the Excel file in READ mode
        // - It provides a byte stream of the .xlsx file to Apache POI
        // - XSSFWorkbook cannot read a file directly from a file path
        // - It needs an InputStream to load workbook data into memory
        // - Using FileInputStream allows POI to parse sheets, rows, and cells

        // Get Sheet
        XSSFSheet sheet1 = wb.getSheet("sh1");

        // ---------- First Row ----------
        XSSFRow row1 = sheet1.getRow(0); // row number 1 (index starts from 0)

        XSSFCell col1 = row1.getCell(0); // column 1
        System.out.println(col1.getStringCellValue());

        XSSFCell col2 = row1.getCell(1); // column 2
        System.out.println(col2.getStringCellValue());

        // ---------- Second Row ----------
        XSSFRow row2 = sheet1.getRow(1); // row number 2

        XSSFCell col21 = row2.getCell(0); // column 1
        System.out.println(col21.getStringCellValue());

        XSSFCell col22 = row2.getCell(1); // column 2
        System.out.println(col22.getStringCellValue());

        XSSFCell col23 = row2.getCell(2); // column 3
        System.out.println(col23.getStringCellValue());

        // Close workbook
        wb.close();
        fis.close();
    }

    public static void main(String[] args) throws Exception {
        readexcelfile();
    }
}