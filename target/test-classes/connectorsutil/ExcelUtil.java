package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil {

    private static final String FILE_PATH = "src/test/resources/users.xlsx";
    private static final String SHEET_LOGIN = "Logins";
    private static final String SHEET_SEARCH = "Search";

    // Public method to initialize or seed login data
    public static void initializeORSeedLoginData() {
        seedFileIfNeeded();
    }

    // Public method to initialize or seed search data
    public static void initializeORSeedSearchData() {
        seedFileIfNeeded();
    }

    // Create or seed Excel file if needed
    private static void seedFileIfNeeded() {
        File file = new File(FILE_PATH);

        if (file.exists() && hasDataInAnySheet(file)) {
            System.out.println("[ExcelUtil] File already seeded");
            return;
        }

        try (Workbook wb = new XSSFWorkbook()) {
            seedLoginSheet(wb);
            seedSearchSheet(wb);

            // Ensure parent directories exist
            file.getParentFile().mkdirs();

            try (FileOutputStream fos = new FileOutputStream(file)) {
                wb.write(fos);
            }

            System.out.println("[ExcelUtil] Excel file created & seeded: " + FILE_PATH);
        } catch (Exception e) {
            System.err.println("[ExcelUtil] Seed failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Seed login sheet with headers and sample data
    private static void seedLoginSheet(Workbook wb) {
        Sheet sheet = wb.createSheet(SHEET_LOGIN);
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Email");
        header.createCell(1).setCellValue("Password");
        header.createCell(2).setCellValue("ExpectedResult");

        String[][] data = {
                {"deyren.saud@dropmeon.com", "sdut7nvut98|o3u4", "false"},
                {"deyren.saud@dropmeon.com", "cskjdv67w r9t7", "false"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(data[i][1]);
            row.createCell(2).setCellValue(Boolean.parseBoolean(data[i][2]));
        }
    }

    // Seed search sheet with headers and sample data
    private static void seedSearchSheet(Workbook wb) {
        Sheet sheet = wb.createSheet(SHEET_SEARCH);
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("SearchTerm");
        header.createCell(1).setCellValue("ShouldSucceed");

        String[][] data = {
                {"Artificial Intelligence", "true"},
                {"Books", "true"},
                {"Scientist", "true"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(Boolean.parseBoolean(data[i][1]));
        }
    }

    // Check if any sheet exists with data (not just empty)
    private static boolean hasDataInAnySheet(File file) {
        try (FileInputStream fis = new FileInputStream(file);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet loginSheet = wb.getSheet(SHEET_LOGIN);
            Sheet searchSheet = wb.getSheet(SHEET_SEARCH);

            boolean loginHasData = loginSheet != null && loginSheet.getPhysicalNumberOfRows() > 1;
            boolean searchHasData = searchSheet != null && searchSheet.getPhysicalNumberOfRows() > 1;

            return loginHasData || searchHasData;

        } catch (Exception e) {
            System.err.println("[ExcelUtil] Error checking existing Excel file: " + e.getMessage());
            return false;
        }
    }

    // Read login data
    public static Object[][] getLoginDataFromExcel() {
        seedFileIfNeeded();
        List<Object[]> list = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = wb.getSheet(SHEET_LOGIN);
            if (sheet != null) {
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue; // skip header
                    list.add(new Object[]{
                            getString(row.getCell(0)),
                            getString(row.getCell(1)),
                            getBoolean(row.getCell(2))
                    });
                }
            }

        } catch (Exception e) {
            System.err.println("[ExcelUtil] Error reading login data: " + e.getMessage());
        }

        return list.toArray(new Object[0][]);
    }

    // Read search data
    public static Object[][] getSearchDataFromExcel() {
        seedFileIfNeeded();
        List<Object[]> list = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = wb.getSheet(SHEET_SEARCH);
            if (sheet != null) {
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue; // skip header
                    list.add(new Object[]{
                            getString(row.getCell(0)),
                            getBoolean(row.getCell(1))
                    });
                }
            }

        } catch (Exception e) {
            System.err.println("[ExcelUtil] Error reading search data: " + e.getMessage());
        }

        return list.toArray(new Object[0][]);
    }

    // Convert a cell to String (supports formula cells)
    private static String getString(Cell c) {
        if (c == null) return "";

        CellType type = c.getCellType();
        if (type == CellType.FORMULA) {
            type = c.getCachedFormulaResultType();
        }

        return switch (type) {
            case STRING -> c.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) c.getNumericCellValue());
            case BOOLEAN -> String.valueOf(c.getBooleanCellValue());
            default -> "";
        };
    }

    // Convert a cell to boolean (supports formula cells)
    private static boolean getBoolean(Cell c) {
        if (c == null) return false;

        CellType type = c.getCellType();
        if (type == CellType.FORMULA) {
            type = c.getCachedFormulaResultType();
        }

        return switch (type) {
            case BOOLEAN -> c.getBooleanCellValue();
            case STRING -> "true".equalsIgnoreCase(c.getStringCellValue().trim());
            case NUMERIC -> c.getNumericCellValue() != 0;
            default -> false;
        };
    }
}
