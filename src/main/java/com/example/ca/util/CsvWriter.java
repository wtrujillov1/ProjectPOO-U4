package com.example.ca.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class CsvWriter {
    private CsvWriter() {}

    public static void write(Path path, List<String[]> rows, String headerComment) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        StringBuilder sb = new StringBuilder();
        if (headerComment != null && !headerComment.isBlank()) {
            sb.append("# ").append(headerComment).append(System.lineSeparator());
        }
        for (String[] row : rows) {
            sb.append(escapeRow(row)).append(System.lineSeparator());
        }
        Files.writeString(path, sb.toString());
    }

    private static String escapeRow(String[] row) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < row.length; i++) {
            String col = row[i] == null ? "" : row[i];
            boolean needQuotes = col.contains(",") || col.contains("\"") || col.contains("\n");
            if (needQuotes) {
                sb.append('"').append(col.replace("\"", "\"\"")).append('"');
            } else {
                sb.append(col);
            }
            if (i < row.length - 1) sb.append(',');
        }
        return sb.toString();
    }
}