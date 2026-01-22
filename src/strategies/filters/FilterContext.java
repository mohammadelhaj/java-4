package strategies.filters;

import models.Media;
import java.util.List;

/**
 * FilterContext class implements the Context role in the Strategy Pattern.
 *
 * This class provides a unified interface for filtering media objects while
 * allowing the filtering strategy to be changed dynamically at runtime.
 * It encapsulates the strategy selection and execution logic.
 *
 * Strategy Pattern Benefits demonstrated by FilterContext:
 * - Provides a stable interface for clients regardless of the filtering strategy
 * - Allows runtime strategy switching without affecting client code
 * - Delegates the actual filtering work to the concrete strategy
 * - Eliminates complex conditional logic for choosing filtering methods
 * - Makes it easy to add new filtering strategies without modifying this class
 *
 * Usage Example:
 *   FilterContext context = new FilterContext();
 *   context.setFilterStrategy(new FilterByTitle());
 *   List<Media> results = context.executeFilter(allMedia, "Java");
 *
 *   context.setFilterStrategy(new FilterByAuthor());
 *   results = context.executeFilter(allMedia, "Dr. Smith");
 */
public class FilterContext {

    private MediaFilter currentFilter;

    /**
     * Default constructor creates a FilterContext without a strategy.
     * A strategy must be set using setFilterStrategy() before executing filters.
     */
    public FilterContext() {
        this.currentFilter = null;
    }

    /**
     * Constructor that accepts an initial filtering strategy.
     *
     * @param initialFilter The initial filter strategy to use
     */
    public FilterContext(MediaFilter initialFilter) {
        this.currentFilter = initialFilter;
    }

    /**
     * Sets the filtering strategy to be used for subsequent filter operations.
     * This allows dynamic strategy switching at runtime.
     *
     * @param filter The filter strategy to use (cannot be null)
     * @throws IllegalArgumentException if filter is null
     */
    public void setFilterStrategy(MediaFilter filter) {
        if (filter == null) {
            throw new IllegalArgumentException("Filter strategy cannot be null");
        }
        this.currentFilter = filter;
    }

    /**
     * Gets the currently set filter strategy.
     *
     * @return The current filter strategy, or null if none is set
     */
    public MediaFilter getCurrentFilterStrategy() {
        return currentFilter;
    }

    /**
     * Executes the current filtering strategy on the provided media list.
     * This is the main method that client code uses to perform filtering.
     *
     * @param allMedia The complete list of media objects to filter
     * @param criterion The search criterion to apply
     * @return A filtered list of media objects based on the current strategy
     * @throws IllegalStateException if no filter strategy has been set
     * @throws IllegalArgumentException if allMedia is null
     */
    public List<Media> executeFilter(List<Media> allMedia, String criterion) {
        // Check if a filter strategy has been set
        if (currentFilter == null) {
            throw new IllegalStateException(
                "No filter strategy has been set. Use setFilterStrategy() first.");
        }

        // Input validation
        if (allMedia == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }

        // Delegate the filtering to the current strategy
        return currentFilter.filter(allMedia, criterion);
    }

    /**
     * Convenience method to execute filtering with a specific strategy
     * without permanently changing the current strategy.
     *
     * @param filter The filter strategy to use for this operation only
     * @param allMedia The complete list of media objects to filter
     * @param criterion The search criterion to apply
     * @return A filtered list of media objects
     */
    public List<Media> executeFilterWithStrategy(MediaFilter filter, List<Media> allMedia, String criterion) {
        if (filter == null) {
            throw new IllegalArgumentException("Filter strategy cannot be null");
        }
        if (allMedia == null) {
            throw new IllegalArgumentException("Media list cannot be null");
        }

        return filter.filter(allMedia, criterion);
    }
}