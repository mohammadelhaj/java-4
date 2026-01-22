package models;

import java.util.List;

/**
 * VideoSession class represents video-based media such as lectures, tutorials, or recordings.
 * Extends the abstract Media class and adds specific attributes for video content.
 */
public class VideoSession extends Media {
    private static final long serialVersionUID = 1L;

    private int durationMinutes;

    public VideoSession(String id, String title, String author, int year, String description, int durationMinutes) {
        super(id, title, author, year, description);
        this.durationMinutes = durationMinutes;
    }

    public VideoSession(String id, String title, String author, int year, String description, int durationMinutes, List<String> subjectCodes) {
        super(id, title, author, year, description, subjectCodes);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getType() {
        return "Video Session";
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %d minutes", durationMinutes);
    }
}