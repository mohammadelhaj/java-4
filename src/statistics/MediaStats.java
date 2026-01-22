package statistics;

import models.Media;

/**
 * MediaStats class represents statistical information about a media item.
 *
 * This helper class is used to store and transport media statistics data
 * for reporting purposes. It provides a clean, type-safe way to combine
 * media objects with their usage statistics.
 *
 * Benefits of this approach:
 * - Encapsulates media and its statistics together
 * - Type-safe alternative to Map entries or arrays
 * - Supports sorting and comparison operations
 * - Extensible for additional statistical metrics
 * - Clear, readable code when working with statistics
 */
public class MediaStats {

    private final Media media;
    private final int accessCount;

    /**
     * Creates a new MediaStats object.
     *
     * @param media The media item these statistics refer to
     * @param accessCount The number of times this media has been accessed
     */
    public MediaStats(Media media, int accessCount) {
        this.media = media;
        this.accessCount = accessCount;
    }

    /**
     * Gets the media item.
     *
     * @return The media object
     */
    public Media getMedia() {
        return media;
    }

    /**
     * Gets the access count for this media.
     *
     * @return The number of times this media has been accessed
     */
    public int getAccessCount() {
        return accessCount;
    }

    /**
     * Gets the media ID for convenience.
     *
     * @return The ID of the media item
     */
    public String getMediaId() {
        return media != null ? media.getId() : "Unknown";
    }

    /**
     * Gets the media title for convenience.
     *
     * @return The title of the media item
     */
    public String getMediaTitle() {
        return media != null ? media.getTitle() : "Unknown";
    }

    /**
     * Gets the media type for convenience.
     *
     * @return The type of the media item
     */
    public String getMediaType() {
        return media != null ? media.getType() : "Unknown";
    }

    @Override
    public String toString() {
        return String.format("MediaStats[%s: %s (%s) - %d accesses]",
                           getMediaId(), getMediaTitle(), getMediaType(), accessCount);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        MediaStats that = (MediaStats) obj;
        return accessCount == that.accessCount &&
               (media != null ? media.equals(that.media) : that.media == null);
    }

    @Override
    public int hashCode() {
        int result = media != null ? media.hashCode() : 0;
        result = 31 * result + accessCount;
        return result;
    }
}