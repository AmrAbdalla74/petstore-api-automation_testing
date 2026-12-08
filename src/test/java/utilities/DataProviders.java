package utilities;


import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "Data")
    public String[][] getLoginData() throws IOException{

        // Excel file path
        String path = System.getProperty("user.dir") + "/testData/Userdata.xlsx";

        // Create XLUtility object
        XLUtility xl = new XLUtility(path);

        // Get number of rows and columns
        int rows = xl.getRowCount("Sheet1");
        int cols = xl.getCellCount("Sheet1",0);

        // Create 2D array
        String[][] apiData = new String[rows][cols];

        // Read data from Excel
        for (int i = 1; i <= rows; i++) {

            for (int j = 0; j < cols; j++) {

                apiData[i - 1][j] = xl.getCellData("Sheet1", i, j);

            }
        }
        return apiData;
    }

    @DataProvider(name = "UserNames")
    public String[] getUserNames() throws IOException{

        // Excel file path
        String path = System.getProperty("user.dir") + "/testData/Userdata.xlsx";

        // Create XLUtility object
        XLUtility xl = new XLUtility(path);

        // Get number of rows
        int rowNum = xl.getRowCount("Sheet1");

        // Create 1D array
        String[] apiData = new String[rowNum];

        // Read data from Excel
        for (int i = 1; i <= rowNum; i++)
        {
          apiData[i - 1] = xl.getCellData("Sheet1", i,1);
        }
        return apiData;
    }
}