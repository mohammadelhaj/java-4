package strategies.filters;

import models.Media;
import java.util.ArrayList;
import java.util.List;

/**
 * FilterByTitle implements a concrete strategy for filtering media by title.
 *
 * This strategy performs a case-insensitive partial match search on media titles.
 * For example, searching for "java" will match "Advanced Java Programming",
 * "Java Fundamentals", "JavaScript Basics", etc.
 *
 * Strategy Pattern Benefits demonstrated:
 * - Encapsulates the title filtering algorithm
 * - Can be easily replaced with different title matching strategies
 * - Independent and reusable across different contexts
 */
public class FilterByTitle implements MediaFilter {

    /**
     * Filters media objects by title using case-insensitive partial matching.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The title search term (case-insensitive)
     * @return A new list containing media whose titles contain the criterion
     * @throws IllegalArgumentException if allMedia is null
     */
    public List<Media> filter(List<Media> allMedia, String criterion) {
        // Input validation
        if (allMedia == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }

        List<Media> filteredMedia = new ArrayList<Media>();

        // Handle empty or null criterion
        if (criterion == null || criterion.trim().isEmpty()) {
            return filteredMedia; // Return empty list for empty search
        }

        String searchTerm = criterion.trim().toLowerCase();

        // Filter media by title
        for (Media media : allMedia) {
            if (media != null && media.getTitle() != null) {
                String mediaTitle = media.getTitle().toLowerCase();
                if (mediaTitle.contains(searchTerm)) {
                    filteredMedia.add(media);
                }
            }
        }

        return filteredMedia;
    }
}