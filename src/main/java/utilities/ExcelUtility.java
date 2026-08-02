package utilities;

// Used to read Excel file
import java.io.FileInputStream;
import java.io.IOException;

// Apache POI Classes
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    // Represents the complete Excel workbook (.xlsx file)
    private Workbook workbook;

    // Represents a single sheet inside the workbook
    private Sheet sheet;

    /**
     * Constructor
     * This automatically opens the Excel file whenever
     * ExcelUtility object is created.
     *
     * Example:
     * ExcelUtility excel = new ExcelUtility(path);
     */
    public ExcelUtility(String excelPath) {

        try {

            // Reads the Excel file from the given path
            FileInputStream fis = new FileInputStream(excelPath);

            // Creates Workbook object from Excel file
            workbook = new XSSFWorkbook(fis);

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    /**
     * Selects the sheet to work on.
     *
     * Example:
     * excel.setSheet("Login");
     */
    public void setSheet(String sheetName) {

//        sheet = workbook.getSheet(sheetName);
    	 sheet = workbook.getSheet(sheetName);

    	    if(sheet == null) {
    	        System.out.println("Sheet NOT FOUND");
    	    }
    	    else {
    	        System.out.println("Sheet Found : " + sheet.getSheetName());
    	    }


    }

    /**
     * Returns total number of rows present in the sheet.
     *
     * Example:
     *
     * Username Password
     * admin    admin123
     * john     pass123
     *
     * Returns 3
     * (Header row is also counted)
     */
    public int getRowCount() {

        return sheet.getPhysicalNumberOfRows();

    }

    /**
     * Returns total number of columns.
     *
     * Example:
     *
     * Username Password Role
     *
     * Returns 3
     */
    public int getColumnCount() {

        return sheet.getRow(0).getLastCellNum();

    }

    /**
     * Reads a particular cell.
     *
     * Example:
     *
     * Username Password
     * admin    admin123
     *
     * getCellData(1,0)
     *
     * Returns "admin"
     */
    public String getCellData(int row, int column) {

        // Converts any datatype (Number, Date, Boolean)
        // into String.
        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(
                sheet.getRow(row).getCell(column));

    }

    /**
     * Converts entire Excel sheet into Object[][]
     *
     * TestNG DataProvider accepts only Object[][]
     *
     * Header row is skipped.
     */
    public Object[][] getSheetData() {

        // Total rows
        int rows = getRowCount();

        // Total columns
        int cols = getColumnCount();

        /*
         * Since first row contains headers,
         * subtract 1 from total rows.
         */
        
        System.out.println("Rows = " + rows);
        System.out.println("Cols = " + cols);
        
        Object[][] data = new Object[rows - 1][cols];

        /*
         * Start loop from row 1.
         *
         * Row 0 = Header
         * Row 1 = Actual Data
         */
        for (int i = 1; i < rows; i++) {
        	System.out.println("Reading Row : " + i);
            // Loop through every column
            for (int j = 0; j < cols; j++) {
            	System.out.println("Reading Cell : " + i + "," + j);
                // Read each cell and store inside Object[][]
                data[i - 1][j] = getCellData(i, j);
                System.out.println("Value = " + data[i - 1][j]);
            }
            System.out.println("Rows : " + rows);
            System.out.println("Columns : " + cols);

        }

        // Return complete data
        return data;

    }

    /**
     * Close workbook after reading.
     * Good practice to release memory.
     */
    public void closeWorkbook() {

        try {

            workbook.close();

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

}