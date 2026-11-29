package com.orangehrm.utilies;



import org.testng.annotations.DataProvider;

import java.io.FileNotFoundException;
import java.util.List;

import static com.orangehrm.base.BaseClass.log;


public class DataProviders {



    @DataProvider
    public static Object[][] validLoginData() throws FileNotFoundException {
        return getSheetData("ValidLoginData");
    }

    @DataProvider
    public static Object[][] invalidLoginData() throws FileNotFoundException {
        return getSheetData("InvalidLoginData");
    }

    @DataProvider
    public static Object[][] DBverifyData() throws FileNotFoundException {
        return getSheetData("DBvalidation");
    }


    public static final String FILE_PATH = System.getProperty("user.dir")+"/src/test/resources/testdata/Testdata.xlsx";
    private static Object[][] getSheetData(String sheetName) throws FileNotFoundException {
        try {
            List<String[]> sheetData = ExcelReaderUtility.getSheetData(FILE_PATH, sheetName);
            Object[][] data = new Object[sheetData.size()][sheetData.get(0).length];

            for(int i=0;i<sheetData.size();i++){
                data[i] = sheetData.get(i);
            }
            return data;
        } catch (FileNotFoundException e) {
            log.error("Unable to read data from excel sheet");
            return null;
        }
    }
}
