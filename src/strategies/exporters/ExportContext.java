package strategies.exporters;

import models.Media;
import java.io.IOException;
import java.util.List;

/**
 * ExportContext class implements the Context role in the Strategy Pattern for export functionality.
 *
 * This class provides a unified interface for exporting media data while allowing
 * the export strategy (format) to be changed dynamically at runtime.
 * It encapsulates the strategy selection and execution logic for data export operations.
 *
 * Strategy Pattern Benefits demonstrated by ExportContext:
 * - Provides stable interface for clients regardless of export format
 * - Allows runtime strategy switching (XML today, CSV tomorrow, JSON next week)
 * - Delegates the actual export work to concrete strategies
 * - Eliminates complex conditional logic for choosing export formats
 * - Makes it easy to add new export formats without modifying this class
 *
 * Usage Examples:
 *   ExportContext context = new ExportContext();
 *   context.setExportStrategy(new XMLExporter());
 *   context.performExport(mediaList, "library.xml");
 *
 *   context.setExportStrategy(new CSVExporter());
 *   context.performExport(mediaList, "library.csv");
 *
 * Future Export Formats (Easy to Add):
 * - JSONExporter: For web APIs and modern data exchange
 * - PDFExporter: For formatted reports and documentation
 * - ExcelExporter: For advanced spreadsheet analysis
 * - HTMLExporter: For web-based reports and viewing
 */
public class ExportContext {

    private DataExporter currentExporter;

    /**
     * Default constructor creates an ExportContext without a strategy.
     * An export strategy must be set using setExportStrategy() before performing exports.
     */
    public ExportContext() {
        this.currentExporter = null;
    }

    /**
     * Constructor that accepts an initial export strategy.
     *
     * @param initialExporter The initial export strategy to use
     */
    public ExportContext(DataExporter initialExporter) {
        this.currentExporter = initialExporter;
    }

    /**
     * Sets the export strategy to be used for subsequent export operations.
     * This allows dynamic strategy switching at runtime.
     *
     * @param exporter The export strategy to use (cannot be null)
     * @throws IllegalArgumentException if exporter is null
     */
    public void setExportStrategy(DataExporter exporter) {
        if (exporter == null) {
            throw new IllegalArgumentException("Export strategy cannot be null");
        }
        this.currentExporter = exporter;
    }

    /**
     * Gets the currently set export strategy.
     *
     * @return The current export strategy, or null if none is set
     */
    public DataExporter getCurrentExportStrategy() {
        return currentExporter;
    }

    /**
     * Performs the export operation using the current export strategy.
     * This is the main method that client code uses to export data.
     *
     * @param mediaList The list of media objects to export
     * @param filename The target filename for the export
     * @throws IllegalStateException if no export strategy has been set
     * @throws IllegalArgumentException if mediaList is null or filename is invalid
     * @throws IOException if there are file I/O errors during export
     */
    public void performExport(List<Media> mediaList, String filename) throws IOException {
        // Check if an export strategy has been set
        if (currentExporter == null) {
            throw new IllegalStateException(
                "No export strategy has been set. Use setExportStrategy() first.");
        }

        // Input validation
        if (mediaList == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }

        // Delegate the export to the current strategy
        currentExporter.export(mediaList, filename);
    }

    /**
     * Convenience method to perform export with a specific strategy
     * without permanently changing the current strategy.
     *
     * @param exporter The export strategy to use for this operation only
     * @param mediaList The list of media objects to export
     * @param filename The target filename for the export
     * @throws IllegalArgumentException if any parameter is null or invalid
     * @throws IOException if there are file I/O errors during export
     */
    public void performExportWithStrategy(DataExporter exporter, List<Media> mediaList, String filename) throws IOException {
        if (exporter == null) {
            throw new IllegalArgumentException("Export strategy cannot be null");
        }
        if (mediaList == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }

        exporter.export(mediaList, filename);
    }

    /**
     * Gets the recommended file extension for the current export strategy.
     * This is a convenience method for file naming.
     *
     * @return The recommended file extension (e.g., ".xml", ".csv")
     * @throws IllegalStateException if no export strategy has been set
     */
    public String getRecommendedFileExtension() {
        if (currentExporter == null) {
            throw new IllegalStateException("No export strategy has been set");
        }

        // Simple class name to extension mapping
        String className = currentExporter.getClass().getSimpleName().toLowerCase();
        if (className.contains("xml")) {
            return ".xml";
        } else if (className.contains("csv")) {
            return ".csv";
        } else if (className.contains("json")) {
            return ".json";
        } else if (className.contains("pdf")) {
            return ".pdf";
        } else {
            return ".txt"; // Default fallback
        }
    }
}