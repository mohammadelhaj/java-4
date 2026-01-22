package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Subject class represents an academic subject that contains media resources.
 * This class is part of the Composite pattern implementation where Subject
 * acts as a container for Media objects.
 */
public class Subject implements Serializable {
    private static final long serialVersionUID = 1L;

    private String code;
    private ArrayList<Media> mediaList;

    public Subject(String code) {
        this.code = code;
        this.mediaList = new ArrayList<>();
    }

    /**
     * Adds a media object to this subject.
     * Automatically adds this subject's code to the media's subject codes list.
     * @param media The media to add
     */
    public void addMedia(Media media) {
        if (media != null && !mediaList.contains(media)) {
            mediaList.add(media);
            // Automatically link the media to this subject
            media.addSubjectCode(this.code);
        }
    }

    /**
     * Removes a media object from this subject.
     * Also removes this subject's code from the media's subject codes list.
     * @param media The media to remove
     * @return true if the media was removed, false otherwise
     */
    public boolean removeMedia(Media media) {
        boolean removed = mediaList.remove(media);
        if (removed && media != null) {
            // Remove the subject code link from the media
            media.removeSubjectCode(this.code);
        }
        return removed;
    }

    /**
     * Gets a copy of the media list to preserve encapsulation.
     * @return List of media objects
     */
    public List<Media> getMediaList() {
        return new ArrayList<>(mediaList);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return String.format("Subject %s - %d media items", code, mediaList.size());
    }
}