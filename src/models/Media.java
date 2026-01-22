package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all media types in the library system.
 * This class provides common attributes and methods for all media objects.
 * Implements Serializable for persistence functionality.
 */
public abstract class Media implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String title;
    protected String author;
    protected int year;
    protected String description;
    protected int accessCount;
    protected List<String> subjectCodes;

    public Media(String id, String title, String author, int year, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.description = description;
        this.accessCount = 0;
        this.subjectCodes = new ArrayList<String>();
    }

    public Media(String id, String title, String author, int year, String description, List<String> subjectCodes) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.description = description;
        this.accessCount = 0;
        this.subjectCodes = subjectCodes != null ? new ArrayList<String>(subjectCodes) : new ArrayList<String>();
    }

    /**
     * Abstract method to be implemented by concrete media types.
     * @return String representing the type of media
     */
    public abstract String getType();

    /**
     * Increments the access count when media is accessed.
     */
    public void incrementAccessCount() {
        this.accessCount++;
    }

    /**
     * Views the media, incrementing the access count and returning the description.
     * @return The media description
     */
    public String view() {
        incrementAccessCount();
        return description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAccessCount() {
        return accessCount;
    }

    public void setAccessCount(int accessCount) {
        this.accessCount = accessCount;
    }

    public List<String> getSubjectCodes() {
        return new ArrayList<String>(subjectCodes);
    }

    public void setSubjectCodes(List<String> subjectCodes) {
        this.subjectCodes = subjectCodes != null ? new ArrayList<String>(subjectCodes) : new ArrayList<String>();
    }

    public void addSubjectCode(String subjectCode) {
        if (subjectCode != null && !subjectCodes.contains(subjectCode)) {
            subjectCodes.add(subjectCode);
        }
    }

    public void removeSubjectCode(String subjectCode) {
        subjectCodes.remove(subjectCode);
    }

    public boolean hasSubjectCode(String subjectCode) {
        return subjectCodes.contains(subjectCode);
    }

    @Override
    public String toString() {
        return String.format("%s: %s by %s (%d) - Accessed %d times",
                            getType(), title, author, year, accessCount);
    }
}