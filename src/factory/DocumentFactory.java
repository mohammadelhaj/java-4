package factory;

import models.Document;
import models.Media;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Concrete factory for creating Document objects.
 *
 * This factory implements the MediaFactory interface and is responsible
 * for creating Document instances with the appropriate attributes.
 *
 * Required specific attributes:
 * - "numberOfPages": The number of pages in the document
 */
public class DocumentFactory implements MediaFactory {

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes) {

        // Validate required specific attributes
        if (specificAttributes == null || !specificAttributes.containsKey("numberOfPages")) {
            throw new IllegalArgumentException(
                "DocumentFactory requires 'numberOfPages' in specificAttributes");
        }

        // Parse and validate numberOfPages
        int numberOfPages;
        try {
            numberOfPages = Integer.parseInt(specificAttributes.get("numberOfPages"));
            if (numberOfPages <= 0) {
                throw new IllegalArgumentException("numberOfPages must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid numberOfPages value: " + specificAttributes.get("numberOfPages"));
        }

        // Generate unique ID for the document
        String id = "DOC_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the document
        return new Document(id, title, author, year, description, numberOfPages);
    }

    @Override
    public Media createMedia(String title, String author, int year, String description,
                           Map<String, String> specificAttributes, List<String> subjectCodes) {

        // Validate required specific attributes
        if (specificAttributes == null || !specificAttributes.containsKey("numberOfPages")) {
            throw new IllegalArgumentException(
                "DocumentFactory requires 'numberOfPages' in specificAttributes");
        }

        // Parse and validate numberOfPages
        int numberOfPages;
        try {
            numberOfPages = Integer.parseInt(specificAttributes.get("numberOfPages"));
            if (numberOfPages <= 0) {
                throw new IllegalArgumentException("numberOfPages must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid numberOfPages value: " + specificAttributes.get("numberOfPages"));
        }

        // Generate unique ID for the document
        String id = "DOC_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return the document with subject codes
        return new Document(id, title, author, year, description, numberOfPages, subjectCodes);
    }
}