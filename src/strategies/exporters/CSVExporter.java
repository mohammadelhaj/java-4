package strategies.exporters;

import models.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * CSVExporter implements a concrete strategy for exporting media data to CSV format.
 *
 * This strategy creates comma-separated values files that are compatible with
 * spreadsheet applications like Excel, Google Sheets, and database import tools.
 * Properly handles CSV formatting including quote escaping and comma handling.
 *
 * CSV Structure:
 * Header: id,type,title,author,year,description,accessCount,specificAttribute,specificValue
 * Data rows with media information, properly escaped for CSV format
 *
 * Strategy Pattern Benefits demonstrated:
 * - Different formatting algorithm than XML export
 * - Optimized for spreadsheet and database compatibility
 * - Handles CSV-specific concerns like comma and quote escaping
 * - Independent implementation that can be enhanced separately
 */
public class CSVExporter implements DataExporter {

    private static final String CSV_SEPARATOR = ",";
    private static final String CSV_QUOTE = "\"";

    /**
     * Exports media list to CSV format.
     *
     * @param mediaList The list of media objects to export
     * @param filename The target CSV filename
     * @throws IOException if file writing fails
     * @throws IllegalArgumentException if mediaList is null or filename is invalid
     */
    public void export(List<Media> mediaList, String filename) throws IOException {
        // Input validation
        if (mediaList == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }

        // Use StringBuilder for efficient string building
        StringBuilder csvContent = new StringBuilder();

        // CSV Header
        csvContent.append("id,type,title,author,year,description,accessCount,specificAttribute,specificValue\n");

        // Export each media item
        for (Media media : mediaList) {
            if (media != null) {
                exportMediaToCSV(media, csvContent);
            }
        }

        // Write to file
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(csvContent.toString());
        }
    }

    /**
     * Converts a single media object to CSV format and appends to the StringBuilder.
     *
     * @param media The media object to convert
     * @param csvContent The StringBuilder to append to
     */
    private void exportMediaToCSV(Media media, StringBuilder csvContent) {
        // Common fields
        csvContent.append(escapeCSV(media.getId())).append(CSV_SEPARATOR);
        csvContent.append(escapeCSV(media.getType())).append(CSV_SEPARATOR);
        csvContent.append(escapeCSV(media.getTitle())).append(CSV_SEPARATOR);
        csvContent.append(escapeCSV(media.getAuthor())).append(CSV_SEPARATOR);
        csvContent.append(media.getYear()).append(CSV_SEPARATOR);
        csvContent.append(escapeCSV(media.getDescription())).append(CSV_SEPARATOR);
        csvContent.append(media.getAccessCount()).append(CSV_SEPARATOR);

        // Type-specific fields
        String specificAttribute = "";
        String specificValue = "";

        if (media instanceof Document) {
            Document doc = (Document) media;
            specificAttribute = "numberOfPages";
            specificValue = String.valueOf(doc.getNumberOfPages());
        } else if (media instanceof VideoSession) {
            VideoSession video = (VideoSession) media;
            specificAttribute = "durationMinutes";
            specificValue = String.valueOf(video.getDurationMinutes());
        } else if (media instanceof OnlineQuiz) {
            OnlineQuiz quiz = (OnlineQuiz) media;
            // For quiz, we'll combine both attributes
            specificAttribute = "estimatedDuration;difficultyLevel";
            specificValue = quiz.getEstimatedDuration() + ";" + quiz.getDifficultyLevel();
        }

        csvContent.append(escapeCSV(specificAttribute)).append(CSV_SEPARATOR);
        csvContent.append(escapeCSV(specificValue));
        csvContent.append("\n");
    }

    /**
     * Escapes CSV field content according to RFC 4180 standards.
     * Rules:
     * - Fields containing commas, quotes, or newlines must be quoted
     * - Quotes within fields must be doubled
     * - Leading/trailing whitespace is preserved within quotes
     *
     * @param field The field content to escape
     * @return The properly escaped CSV field
     */
    private String escapeCSV(String field) {
        if (field == null) {
            return "";
        }

        // Check if field needs quoting
        boolean needsQuoting = field.contains(CSV_SEPARATOR) ||
                              field.contains(CSV_QUOTE) ||
                              field.contains("\n") ||
                              field.contains("\r");

        if (needsQuoting) {
            // Escape existing quotes by doubling them
            String escapedField = field.replace(CSV_QUOTE, CSV_QUOTE + CSV_QUOTE);
            return CSV_QUOTE + escapedField + CSV_QUOTE;
        } else {
            return field;
        }
    }
}