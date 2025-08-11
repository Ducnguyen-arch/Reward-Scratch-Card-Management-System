package com.example.rewardscratchcardmanagementsystem.until;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CSVUtil {

    private static final int MAX_ROWS = 20000;
    private static final long MAX_FILE_SIZE = 20 * 1024 * 1024; // 20MB


     // Valid CSV file
    public static void validateCsvFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File không được để trống");
        }
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("File quá lớn. Kích thước tối đa file: " + (MAX_FILE_SIZE / 1024 / 1024) + "MB");
        }
        String filename = file.getOriginalFilename();
        if (!filename.toLowerCase().endsWith(".csv")) {
            throw new IllegalArgumentException("File phải có định dạng CSV");
        }
    }

    //Đọc file và valid file csv
    public static List<String[]> readCsvFile(MultipartFile file) throws IOException, CsvException {
        validateCsvFile(file);

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();
            if (records.isEmpty()) {
                throw new IllegalArgumentException("File CSV không có gì!");
            }

            if (records.size() > MAX_ROWS) {
                throw new IllegalArgumentException("File có quá nhiều dòng. Tối đa là: " + MAX_ROWS + "dòng.");
            }
            String[] header = records.get(0);
            validateCsvHeader(header);
            return records;
        }
    }


     //Valid CSV header format
    private static void validateCsvHeader(String[] header) {
        if (header.length < 3) {
            throw new IllegalArgumentException("CSV phải có 3 column header chính là: cardCode, cardValue, provider");
        }

        boolean hasCardCode = false;
        boolean hasCardValue = false;
        boolean hasProvider = false;

        for (String column : header) {
            String trimmed = column.trim().toLowerCase();
            if (trimmed.equals("cardcode") || trimmed.equals("card_code")) {
                hasCardCode = true;
            } else if (trimmed.equals("cardvalue") || trimmed.equals("card_value")) {
                hasCardValue = true;
            } else if (trimmed.equals("provider")) {
                hasProvider = true;
            }
        }

        if (!hasCardCode || !hasCardValue || !hasProvider) {
            throw new IllegalArgumentException("CSV thiếu các cột header chính: cardCode, cardValue, provider");
        }
    }

    //chuẩn hóa file CSV
    public static String standardFileCsvValue(String value) {
        if (value == null) {
            return null;
        }
        return value.trim()
                .replaceAll("^\"|\"$", "") // Remove quotes
                .replaceAll("\\s+", " ");   // Normalize whitespace
    }

}
