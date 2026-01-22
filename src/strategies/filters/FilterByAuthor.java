package strategies.filters;

import models.Media;
import java.util.ArrayList;
import java.util.List;

/**
 * FilterByAuthor implements a concrete strategy for filtering media by author.
 *
 * This strategy performs exact matching (case-insensitive) on author names.
 * For example, searching for "Dr. Smith" will match exactly "Dr. Smith" but
 * not "Dr. John Smith" or "Smith".
 *
 * Strategy Pattern Benefits demonstrated:
 * - Encapsulates the author filtering algorithm
 * - Different matching logic than title filter (exact vs partial)
 * - Can be easily modified to use partial matching if needed
 * - Completely independent from other filtering strategies
 */
public class FilterByAuthor implements MediaFilter {

    /**
     * Filters media objects by author using case-insensitive exact matching.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The exact author name to search for (case-insensitive)
     * @return A new list containing media whose author matches the criterion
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

        String searchAuthor = criterion.trim().toLowerCase();

        // Filter media by author (exact match)
        for (Media media : allMedia) {
            if (media != null && media.getAuthor() != null) {
                String mediaAuthor = media.getAuthor().toLowerCase();
                if (mediaAuthor.equals(searchAuthor)) {
                    filteredMedia.add(media);
                }
            }
        }

        return filteredMedia;
    }
}