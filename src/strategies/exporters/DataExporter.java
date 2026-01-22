package strategies.exporters;

import models.Media;
import java.io.IOException;
import java.util.List;

/**
 * DataExporter interface for the Strategy Pattern implementation for export functionality.
 *
 * This interface defines the contract for all data export strategies.
 * Each concrete strategy implements a different export format for media data.
 *
 * Strategy Pattern Benefits for Export:
 * - Easy to add new export formats (JSON, PDF, Excel, etc.) without modifying existing code
 * - Each export format is independent and can be optimized separately
 * - Eliminates complex if/else statements for format selection
 * - Client code can dynamically choose export format at runtime
 * - Promotes Open/Closed Principle (open for extension, closed for modification)
 *
 * Examples of export strategies:
 * - XMLExporter: Export to XML format for structured data exchange
 * - CSVExporter: Export to CSV format for spreadsheet compatibility
 * - JSONExporter: Export to JSON format for web applications
 * - PDFExporter: Export to PDF format for reports and documentation
 * - ExcelExporter: Export to Excel format for advanced data analysis
 */
public interface DataExporter {

    /**
     * Exports a list of media objects to a file in the specific format.
     *
     * @param mediaList The list of media objects to export
     * @param filename The target filename (including path if needed)
     * @throws IOException if there are any file I/O errors during export
     * @throws IllegalArgumentException if mediaList is null or filename is invalid
     */
    void export(List<Media> mediaList, String filename) throws IOException;
}