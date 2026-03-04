package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Class Name: ExcelReaderUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class for reading data from Excel files using Apache POI.
 *              Provides a method to fetch cell values from a given sheet, row, and column.
 */
public class ExcelReaderUtil {
    
    /**
     * Method Name: readData
     * Author: Nikitta Kuriakose
     * Description: Reads data from an Excel file at the specified file path, sheet name,
     *              row number, and column number. Uses DataFormatter to handle different cell types.
     * Return Type: String
     * Parameters:
     *   - String filePath: Path to the Excel file
     *   - String sheetName: Name of the sheet to read from
     *   - int rowNumber: Row index of the cell
     *   - int columnNumber: Column index of the cell
     */
    public static String readData(String filePath, String sheetName, int rowNumber, int columnNumber) throws Exception {

        String value = null;

        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            XSSFRow xssfRow = sheet.getRow(rowNumber);
            XSSFCell xssfCell = xssfRow.getCell(columnNumber);

            DataFormatter dataFormatter = new DataFormatter();
            value = dataFormatter.formatCellValue(xssfCell);

            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return value;
    }
}