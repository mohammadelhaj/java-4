package strategies.filters;

import models.Media;
import java.util.List;

/**
 * MediaFilter interface for the Strategy Pattern implementation.
 *
 * This interface defines the contract for all media filtering strategies.
 * Each concrete strategy implements a different way to filter media objects
 * based on various criteria.
 *
 * Strategy Pattern Benefits:
 * - Easy to add new filtering criteria without modifying existing code
 * - Eliminates complex if/else or switch statements
 * - Each filter strategy is independent and testable
 * - Client code can dynamically switch between different filtering algorithms
 * - Promotes Open/Closed Principle (open for extension, closed for modification)
 *
 * Examples of filter strategies:
 * - FilterByTitle: Search by media title
 * - FilterByAuthor: Search by author name
 * - FilterBySubject: Search by academic subject
 * - FilterByYear: Search by publication year
 * - FilterByMediaType: Search by type (document, video, quiz)
 */
public interface MediaFilter {

    /**
     * Filters a list of media objects based on the specified criterion.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The search criterion (e.g., title keyword, author name, etc.)
     * @return A new list containing only the media objects that match the criterion
     * @throws IllegalArgumentException if allMedia is null or if the criterion is invalid
     */
    List<Media> filter(List<Media> allMedia, String criterion);
}