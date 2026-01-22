package strategies.filters;

import models.Media;
import java.util.ArrayList;
import java.util.List;

/**
 * FilterBySubject implements a concrete strategy for filtering media by subject code.
 *
 * This strategy filters media based on the academic subjects they belong to.
 * For example, searching for "NFP121" would return all media related to that subject.
 *
 * Strategy Pattern Benefits demonstrated:
 * - Encapsulates subject-based filtering logic
 * - Can be enhanced without affecting other filter strategies
 * - Uses the media-subject mapping through Media.getSubjectCodes()
 */
public class FilterBySubject implements MediaFilter {

    /**
     * Filters media objects by subject code.
     * Returns media that have the specified subject code in their subject codes list.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The subject code to search for (e.g., "NFP121", "NFP107")
     * @return List of media that belong to the specified subject
     * @throws IllegalArgumentException if allMedia is null
     */
    public List<Media> filter(List<Media> allMedia, String criterion) {
        // Input validation
        if (allMedia == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }

        List<Media> filteredMedia = new ArrayList<Media>();

        // Return empty list if criterion is null or empty
        if (criterion == null || criterion.trim().isEmpty()) {
            return filteredMedia;
        }

        String searchCriterion = criterion.trim();

        // Filter media by subject code
        for (Media media : allMedia) {
            if (media != null && media.hasSubjectCode(searchCriterion)) {
                filteredMedia.add(media);
            }
        }

        return filteredMedia;
    }
}