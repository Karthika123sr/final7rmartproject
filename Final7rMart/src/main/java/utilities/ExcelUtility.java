package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {

    public static String readStringData(int row, int col, String sheet) throws IOException {

        try (FileInputStream fis = new FileInputStream(Constant.TESTDATAFILE);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sh = workbook.getSheet(sheet);
            XSSFRow r = sh.getRow(row);
            XSSFCell c = r.getCell(col);

            return c.getStringCellValue();
        }
    }

    public static String readIntegerData(int row, int col, String sheet) throws IOException {

        try (FileInputStream fis = new FileInputStream(Constant.TESTDATAFILE);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sh = workbook.getSheet(sheet);
            XSSFRow r = sh.getRow(row);
            XSSFCell c = r.getCell(col);

            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(c);
        }
    }
}

