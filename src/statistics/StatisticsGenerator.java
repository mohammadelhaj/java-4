package statistics;

import models.*;
import java.util.*;

/**
 * StatisticsGenerator class provides comprehensive analytics and reporting
 * functionality for media access patterns in the library system.
 *
 * This class analyzes media usage data to generate insights about:
 * - Most accessed media by subject or specialty
 * - Overall library usage patterns
 * - Usage trends and statistics
 *
 * Features:
 * - Subject-level media access analysis
 * - Specialty-level aggregated statistics
 * - Library-wide usage reports
 * - Sorted results by access count
 * - Extensible design for additional metrics
 *
 * Usage Statistics Benefits:
 * - Identify popular content for procurement decisions
 * - Optimize resource allocation based on usage patterns
 * - Generate reports for academic administration
 * - Support evidence-based collection development
 * - Monitor student engagement with different media types
 */
public class StatisticsGenerator {

    private final Library library;

    /**
     * Creates a new StatisticsGenerator for the given library.
     *
     * @param library The library to analyze statistics for
     */
    public StatisticsGenerator(Library library) {
        this.library = library;
    }

    /**
     * Gets the most accessed media within a specific subject, sorted by access count.
     *
     * @param subject The subject to analyze
     * @return LinkedHashMap of media to access counts, sorted by access count (descending)
     */
    public Map<Media, Integer> getMostAccessedMediaBySubject(models.Subject subject) {
        if (subject == null) {
            return new LinkedHashMap<Media, Integer>();
        }

        // Get all media in this subject
        List<Media> subjectMedia = subject.getMediaList();

        // Create map with media and their access counts
        Map<Media, Integer> mediaAccessMap = new HashMap<Media, Integer>();
        for (Media media : subjectMedia) {
            if (media != null) {
                mediaAccessMap.put(media, media.getAccessCount());
            }
        }

        // Sort by access count (descending) and return as LinkedHashMap
        return sortMediaByAccessCount(mediaAccessMap);
    }

    /**
     * Gets the most accessed media across all subjects within a specialty.
     *
     * @param specialty The specialty to analyze
     * @return LinkedHashMap of media to access counts, sorted by access count (descending)
     */
    public Map<Media, Integer> getMostAccessedMediaBySpecialty(Specialty specialty) {
        if (specialty == null) {
            return new LinkedHashMap<Media, Integer>();
        }

        // Collect all media from all subjects in this specialty
        Map<Media, Integer> mediaAccessMap = new HashMap<Media, Integer>();

        for (models.Subject subject : specialty.getSubjects()) {
            for (Media media : subject.getMediaList()) {
                if (media != null) {
                    // Use the higher access count if media appears in multiple subjects
                    int currentCount = mediaAccessMap.getOrDefault(media, 0);
                    int mediaCount = media.getAccessCount();
                    mediaAccessMap.put(media, Math.max(currentCount, mediaCount));
                }
            }
        }

        // Sort by access count (descending) and return as LinkedHashMap
        return sortMediaByAccessCount(mediaAccessMap);
    }

    /**
     * Generates an overall report of the top 10 most accessed media across the entire library.
     *
     * @return List of MediaStats objects for the most accessed media (top 10)
     */
    public List<MediaStats> generateOverallReport() {
        // Get all media from the library
        List<Media> allMedia = library.getAllMedia();

        // Convert to MediaStats objects
        List<MediaStats> allStats = new ArrayList<MediaStats>();
        for (Media media : allMedia) {
            if (media != null) {
                allStats.add(new MediaStats(media, media.getAccessCount()));
            }
        }

        // Sort by access count (descending)
        Collections.sort(allStats, new Comparator<MediaStats>() {
            public int compare(MediaStats a, MediaStats b) {
                // Sort by access count descending, then by title for stable sorting
                int accessCompare = Integer.compare(b.getAccessCount(), a.getAccessCount());
                if (accessCompare != 0) {
                    return accessCompare;
                }
                return a.getMediaTitle().compareTo(b.getMediaTitle());
            }
        });

        // Return top 10 (or fewer if library has less than 10 media items)
        int limit = Math.min(10, allStats.size());
        return new ArrayList<MediaStats>(allStats.subList(0, limit));
    }

    /**
     * Generates statistics for media types across the library.
     *
     * @return Map of media type to count
     */
    public Map<String, Integer> getMediaTypeDistribution() {
        Map<String, Integer> typeDistribution = new HashMap<String, Integer>();

        for (Media media : library.getAllMedia()) {
            if (media != null) {
                String mediaType = media.getType();
                typeDistribution.put(mediaType, typeDistribution.getOrDefault(mediaType, 0) + 1);
            }
        }

        return typeDistribution;
    }

    /**
     * Calculates the average access count across all media.
     *
     * @return The average access count, or 0.0 if no media exists
     */
    public double getAverageAccessCount() {
        List<Media> allMedia = library.getAllMedia();
        if (allMedia.isEmpty()) {
            return 0.0;
        }

        int totalAccesses = 0;
        for (Media media : allMedia) {
            if (media != null) {
                totalAccesses += media.getAccessCount();
            }
        }

        return (double) totalAccesses / allMedia.size();
    }

    /**
     * Gets the total number of accesses across the entire library.
     *
     * @return The total access count
     */
    public int getTotalAccessCount() {
        int totalAccesses = 0;
        for (Media media : library.getAllMedia()) {
            if (media != null) {
                totalAccesses += media.getAccessCount();
            }
        }
        return totalAccesses;
    }

    /**
     * Finds media with zero access count (unused media).
     *
     * @return List of media that have never been accessed
     */
    public List<Media> getUnusedMedia() {
        List<Media> unusedMedia = new ArrayList<Media>();
        for (Media media : library.getAllMedia()) {
            if (media != null && media.getAccessCount() == 0) {
                unusedMedia.add(media);
            }
        }
        return unusedMedia;
    }

    /**
     * Helper method to sort media by access count (descending).
     *
     * @param mediaAccessMap Map of media to access counts
     * @return LinkedHashMap sorted by access count (descending)
     */
    private LinkedHashMap<Media, Integer> sortMediaByAccessCount(Map<Media, Integer> mediaAccessMap) {
        // Convert map entries to list for sorting
        List<Map.Entry<Media, Integer>> entries = new ArrayList<Map.Entry<Media, Integer>>(mediaAccessMap.entrySet());

        // Sort by access count (descending), then by title for stable sorting
        Collections.sort(entries, new Comparator<Map.Entry<Media, Integer>>() {
            public int compare(Map.Entry<Media, Integer> a, Map.Entry<Media, Integer> b) {
                // Sort by access count descending
                int accessCompare = Integer.compare(b.getValue(), a.getValue());
                if (accessCompare != 0) {
                    return accessCompare;
                }
                // If access counts are equal, sort by title for stable ordering
                String titleA = a.getKey().getTitle();
                String titleB = b.getKey().getTitle();
                return titleA.compareTo(titleB);
            }
        });

        // Build LinkedHashMap to preserve sort order
        LinkedHashMap<Media, Integer> sortedMap = new LinkedHashMap<Media, Integer>();
        for (Map.Entry<Media, Integer> entry : entries) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }

    /**
     * Gets general library statistics summary.
     *
     * @return Map containing various library statistics
     */
    public Map<String, Object> getLibrarySummary() {
        Map<String, Object> summary = new HashMap<String, Object>();

        summary.put("totalMedia", library.getAllMedia().size());
        summary.put("totalStudents", library.getStudents().size());
        summary.put("totalSpecialties", library.getSpecialties().size());
        summary.put("totalAccesses", getTotalAccessCount());
        summary.put("averageAccesses", getAverageAccessCount());
        summary.put("unusedMediaCount", getUnusedMedia().size());
        summary.put("mediaTypeDistribution", getMediaTypeDistribution());

        return summary;
    }
}