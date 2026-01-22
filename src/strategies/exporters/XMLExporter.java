package strategies.exporters;

import models.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * XMLExporter implements a concrete strategy for exporting media data to XML format.
 *
 * This strategy creates well-formatted XML files with proper structure and escaping.
 * The XML format is ideal for data interchange, configuration files, and structured
 * document storage.
 *
 * XML Structure:
 * <library>
 *   <media type="document" id="...">
 *     <title>...</title>
 *     <author>...</author>
 *     <year>...</year>
 *     <description>...</description>
 *     <numberOfPages>...</numberOfPages>
 *   </media>
 *   ...
 * </library>
 *
 * Strategy Pattern Benefits demonstrated:
 * - Encapsulates XML formatting logic separately from other export formats
 * - Can be easily replaced or enhanced without affecting other exporters
 * - Handles XML-specific concerns like character escaping
 */
public class XMLExporter implements DataExporter {

    /**
     * Exports media list to XML format.
     *
     * @param mediaList The list of media objects to export
     * @param filename The target XML filename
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
        StringBuilder xmlContent = new StringBuilder();

        // XML declaration and root element
        xmlContent.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xmlContent.append("<library>\n");

        // Export each media item
        for (Media media : mediaList) {
            if (media != null) {
                exportMediaToXML(media, xmlContent);
            }
        }

        // Close root element
        xmlContent.append("</library>\n");

        // Write to file
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(xmlContent.toString());
        }
    }

    /**
     * Converts a single media object to XML format and appends to the StringBuilder.
     *
     * @param media The media object to convert
     * @param xmlContent The StringBuilder to append to
     */
    private void exportMediaToXML(Media media, StringBuilder xmlContent) {
        // Determine media type and specific attributes
        String mediaType = media.getType().toLowerCase().replace(" ", "");

        // Start media element with type and id attributes
        xmlContent.append("  <media type=\"").append(escapeXML(mediaType))
                  .append("\" id=\"").append(escapeXML(media.getId())).append("\">\n");

        // Common attributes
        xmlContent.append("    <title>").append(escapeXML(media.getTitle())).append("</title>\n");
        xmlContent.append("    <author>").append(escapeXML(media.getAuthor())).append("</author>\n");
        xmlContent.append("    <year>").append(media.getYear()).append("</year>\n");
        xmlContent.append("    <description>").append(escapeXML(media.getDescription())).append("</description>\n");
        xmlContent.append("    <accessCount>").append(media.getAccessCount()).append("</accessCount>\n");

        // Type-specific attributes
        if (media instanceof Document) {
            Document doc = (Document) media;
            xmlContent.append("    <numberOfPages>").append(doc.getNumberOfPages()).append("</numberOfPages>\n");
        } else if (media instanceof VideoSession) {
            VideoSession video = (VideoSession) media;
            xmlContent.append("    <durationMinutes>").append(video.getDurationMinutes()).append("</durationMinutes>\n");
        } else if (media instanceof OnlineQuiz) {
            OnlineQuiz quiz = (OnlineQuiz) media;
            xmlContent.append("    <estimatedDuration>").append(quiz.getEstimatedDuration()).append("</estimatedDuration>\n");
            xmlContent.append("    <difficultyLevel>").append(escapeXML(quiz.getDifficultyLevel())).append("</difficultyLevel>\n");
        }

        // Close media element
        xmlContent.append("  </media>\n");
    }

    /**
     * Escapes special XML characters to prevent malformed XML.
     * Handles: &, <, >, ", '
     *
     * @param text The text to escape
     * @return The escaped text safe for XML
     */
    private String escapeXML(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                  .replace("<", "&lt;")
                  .replace(">", "&gt;")
                  .replace("\"", "&quot;")
                  .replace("'", "&apos;");
    }
}