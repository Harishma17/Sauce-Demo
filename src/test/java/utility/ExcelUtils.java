package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static Object[][] getTestData(String filePath, String sheetName) throws IOException {

        // Use try-with-resources to auto close file & workbook
        try (FileInputStream file = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(file)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            int rows = sheet.getLastRowNum(); // last row index
            int cols = sheet.getRow(0).getLastCellNum(); // total columns

            Object[][] data = new Object[rows][cols];

            DataFormatter formatter = new DataFormatter();

            // Start from row 1 (skip header)
            for (int i = 1; i <= rows; i++) {
                for (int j = 0; j < cols; j++) {

                    if (sheet.getRow(i) != null && sheet.getRow(i).getCell(j) != null) {
                        data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
                    } else {
                        data[i - 1][j] = ""; // handle empty cells
                    }
                }
            }

            return data;
        }
    }
}