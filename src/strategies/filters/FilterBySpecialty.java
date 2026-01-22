package strategies.filters;

import models.Media;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * FilterBySpecialty implements a concrete strategy for filtering media by specialty/major.
 *
 * This strategy filters media based on academic specialties (e.g., "Informatique",
 * "Electronique"). It returns all media that belongs to subjects
 * within the specified specialty.
 *
 * Strategy Pattern Benefits demonstrated:
 * - Provides a different granularity of filtering than subject-based
 * - Can be implemented independently of other filtering strategies
 * - Uses predefined mappings of specialties to their subject codes
 */
public class FilterBySpecialty implements MediaFilter {

    // Predefined mapping of specialties to their subject codes
    // In a real application, this would come from a database or configuration
    private static final Map<String, List<String>> specialtySubjectMap = new HashMap<String, List<String>>();

    static {
        // Initialize specialty-to-subject mappings based on the XML data
        List<String> informatiqueSubjects = new ArrayList<String>();
        informatiqueSubjects.add("NFP121");
        informatiqueSubjects.add("NFP115");
        informatiqueSubjects.add("NFP136");
        informatiqueSubjects.add("NFP107");
        informatiqueSubjects.add("NFA035");
        specialtySubjectMap.put("Informatique", informatiqueSubjects);
        specialtySubjectMap.put("Computer Science", informatiqueSubjects); // English alias

        List<String> electroniqueSubjects = new ArrayList<String>();
        electroniqueSubjects.add("PHY201");
        electroniqueSubjects.add("MAT101");
        electroniqueSubjects.add("ELE205");
        electroniqueSubjects.add("ELE201");
        electroniqueSubjects.add("ELE210");
        specialtySubjectMap.put("Electronique", electroniqueSubjects);
        specialtySubjectMap.put("Electronics", electroniqueSubjects); // English alias
    }

    /**
     * Filters media objects by specialty/major name.
     * Returns media that belong to any subject within the specified specialty.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The specialty name to search for (e.g., "Informatique", "Computer Science")
     * @return List of media that belong to subjects within the specified specialty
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

        // Get subject codes for the specified specialty
        List<String> specialtySubjects = specialtySubjectMap.get(searchCriterion);
        if (specialtySubjects == null) {
            // Try case-insensitive lookup
            for (String key : specialtySubjectMap.keySet()) {
                if (key.equalsIgnoreCase(searchCriterion)) {
                    specialtySubjects = specialtySubjectMap.get(key);
                    break;
                }
            }
        }

        // If specialty not found, return empty list
        if (specialtySubjects == null) {
            return filteredMedia;
        }

        // Filter media that belong to any subject within this specialty
        for (Media media : allMedia) {
            if (media != null) {
                for (String subjectCode : specialtySubjects) {
                    if (media.hasSubjectCode(subjectCode)) {
                        filteredMedia.add(media);
                        break; // Found a match, no need to check other subjects for this media
                    }
                }
            }
        }

        return filteredMedia;
    }
}