package com.orangehrm.utilies;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.orangehrm.base.BaseClass.log;

public class ExcelReaderUtility {

    public static List<String[]> getSheetData(String filePath, String sheetName) throws FileNotFoundException {
        List<String[]> data = new ArrayList<>();

        try(FileInputStream fls = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fls)){
            Sheet sheet = workbook.getSheet(sheetName);
            if(sheet == null){
                log.error("Unable to get the file");
                throw new IllegalArgumentException("Sheet"+sheetName+"Doesn't exists");
            }
            for(Row row: sheet){
                if(row.getRowNum()==0){
                    continue;
                }
                // read cells in the row
                List<String> rowData = new ArrayList<>();
                for(Cell cell: row){
                rowData.add(getCellValue(cell));
                }
                data.add(rowData.toArray(new String[0]));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }
    public static String getCellValue(Cell cell)
    {
        if (cell==null)
            return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield cell.getDateCellValue().toString();
                }
                yield String.valueOf((int) cell.getNumericCellValue());
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> "";
        };

    }
}
