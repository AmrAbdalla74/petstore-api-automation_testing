package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Excel (.xlsx) helper class based on Apache POI.
 * Row and column indexes start from 0 (row 0 = header row).
 */
public class XLUtility {

    private final String path;
    private final DataFormatter formatter = new DataFormatter();

    public XLUtility(String path) {
        this.path = path;
    }

    // Returns the number of data rows (header row not counted)
    public int getRowCount(String sheetName) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fi)) {
            return getSheet(wb, sheetName).getLastRowNum();
        }
    }

    // Returns the number of cells (columns) in the given row
    public int getCellCount(String sheetName, int rowNum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fi)) {
            Row row = getSheet(wb, sheetName).getRow(rowNum);
            return row == null ? 0 : row.getLastCellNum();
        }
    }

    // Reads any cell as text (numbers, dates and formulas are formatted as displayed in Excel)
    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fi)) {
            Row row = getSheet(wb, sheetName).getRow(rowNum);
            if (row == null) return "";
            Cell cell = row.getCell(colNum);
            if (cell == null) return "";
            return formatter.formatCellValue(cell);
        }
    }

    // Writes a value into a cell (creates the file, sheet, row and cell if they don't exist)
    public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {
        try (Workbook wb = openOrCreate()) {
            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) sheet = wb.createSheet(sheetName);

            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);

            Cell cell = row.getCell(colNum);
            if (cell == null) cell = row.createCell(colNum);
            cell.setCellValue(data);

            save(wb);
        }
    }

    // Colors a cell green (use for passed tests)
    public void fillGreenColor(String sheetName, int rowNum, int colNum) throws IOException {
        fillColor(sheetName, rowNum, colNum, IndexedColors.GREEN);
    }

    // Colors a cell red (use for failed tests)
    public void fillRedColor(String sheetName, int rowNum, int colNum) throws IOException {
        fillColor(sheetName, rowNum, colNum, IndexedColors.RED);
    }

    // ---------------- private helpers ----------------

    private void fillColor(String sheetName, int rowNum, int colNum, IndexedColors color) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fi)) {
            Sheet sheet = getSheet(wb, sheetName);
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);
            Cell cell = row.getCell(colNum);
            if (cell == null) cell = row.createCell(colNum);

            CellStyle style = wb.createCellStyle();
            style.setFillForegroundColor(color.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cell.setCellStyle(style);

            // fi is still open here; write to the same path after reading is done
            save(wb);
        }
    }

    private Sheet getSheet(Workbook wb, String sheetName) {
        Sheet sheet = wb.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException(
                    "Sheet '" + sheetName + "' not found in " + path
                            + ". Check the sheet name (tab name) inside the Excel file.");
        }
        return sheet;
    }

    private Workbook openOrCreate() throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            File parent = file.getParentFile();
            if (parent != null) parent.mkdirs();
            return new org.apache.poi.xssf.usermodel.XSSFWorkbook();
        }
        try (FileInputStream fi = new FileInputStream(file)) {
            return WorkbookFactory.create(fi);
        }
    }

    private void save(Workbook wb) throws IOException {
        try (FileOutputStream fo = new FileOutputStream(path)) {
            wb.write(fo);
        }
    }
}
