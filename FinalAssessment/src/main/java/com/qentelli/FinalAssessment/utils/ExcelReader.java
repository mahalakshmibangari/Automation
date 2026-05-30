package com.qentelli.FinalAssessment.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    // Read single cell value
    public static String getCellData(
            String filePath,
            String sheetName,
            int rowNumber,
            int cellNumber) {

        try (
                FileInputStream fis =
                        new FileInputStream(filePath);

                Workbook workbook =
                        new XSSFWorkbook(fis)
        ) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            Row row =
                    sheet.getRow(rowNumber);

            return row.getCell(cellNumber)
                    .toString()
                    .trim();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";
    }


    // Read complete row data
    public static String[] getTestData(
            String filePath,
            String sheetName,
            int rowNumber) {

        try (
                FileInputStream fis =
                        new FileInputStream(filePath);

                Workbook workbook =
                        new XSSFWorkbook(fis)
        ) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            Row row =
                    sheet.getRow(rowNumber);

            int cellCount =
                    row.getLastCellNum();

            String[] data =
                    new String[cellCount];

            for (int i = 0; i < cellCount; i++) {

                data[i] =
                        row.getCell(i)
                                .toString()
                                .trim();
            }

            return data;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // Write Username and Password
    public static void writeGeneratedData(
            String filePath,
            String sheetName,
            int rowNumber,
            String username,
            String password) {

        try (
                FileInputStream fis =
                        new FileInputStream(filePath);

                Workbook workbook =
                        new XSSFWorkbook(fis)
        ) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            Row row =
                    sheet.getRow(rowNumber);

            if (row == null) {
                row =
                        sheet.createRow(rowNumber);
            }

            row.createCell(0)
                    .setCellValue(username);

            row.createCell(1)
                    .setCellValue(password);

            fis.close();

            FileOutputStream fos =
                    new FileOutputStream(filePath);

            workbook.write(fos);

            fos.close();

            System.out.println(
                    "Username & Password written successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Get last row number
    public static int getLastRowNumber(
            String filePath,
            String sheetName) {

        try (
                FileInputStream fis =
                        new FileInputStream(filePath);

                Workbook workbook =
                        new XSSFWorkbook(fis)
        ) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            return sheet.getLastRowNum();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }


    // Append runtime data dynamically
    public static void appendRowData(
            String filePath,
            String sheetName,
            String[] values) {

        try (
                FileInputStream fis =
                        new FileInputStream(filePath);

                Workbook workbook =
                        new XSSFWorkbook(fis)
        ) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            int lastRow =
                    sheet.getLastRowNum();

            Row row =
                    sheet.createRow(lastRow + 1);

            for (int i = 0; i < values.length; i++) {

                row.createCell(i)
                        .setCellValue(values[i]);
            }

            fis.close();

            FileOutputStream fos =
                    new FileOutputStream(filePath);

            workbook.write(fos);

            fos.close();

            System.out.println(
                    "Runtime Data Appended Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}