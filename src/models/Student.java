package models;

import observers.Observer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Student class represents a student user in the library system.
 * Students have access to specific subjects based on their specialty.
 *
 * Implements Observer interface to receive notifications when new media
 * is added to the library. This demonstrates the Observer pattern where
 * students are automatically notified of relevant new content.
 *
 * Observer Pattern Benefits for Student:
 * - Automatic notification when relevant media is added
 * - Decoupled from Library - doesn't need to poll for updates
 * - Can maintain own notification history
 * - Easy to extend notification behavior without affecting Library
 */
public class Student implements Serializable, Observer {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private String specialtyName;
    private ArrayList<String> subjectCodes;
    private ArrayList<String> notifications;

    public Student(String username, String password, String specialtyName) {
        this.username = username;
        this.password = password;
        this.specialtyName = specialtyName;
        this.subjectCodes = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    /**
     * Checks if the student has access to a specific subject.
     * @param code The subject code to check
     * @return true if the student has the subject, false otherwise
     */
    public boolean hasSubject(String code) {
        return subjectCodes.contains(code);
    }

    /**
     * Adds a subject code to the student's list of subjects.
     * @param subjectCode The subject code to add
     */
    public void addSubjectCode(String subjectCode) {
        if (subjectCode != null && !subjectCodes.contains(subjectCode)) {
            subjectCodes.add(subjectCode);
        }
    }

    /**
     * Removes a subject code from the student's list.
     * @param subjectCode The subject code to remove
     * @return true if removed, false otherwise
     */
    public boolean removeSubjectCode(String subjectCode) {
        return subjectCodes.remove(subjectCode);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSpecialtyName() {
        return specialtyName;
    }

    public void setSpecialtyName(String specialtyName) {
        this.specialtyName = specialtyName;
    }

    /**
     * Gets a copy of the subject codes list to preserve encapsulation.
     * @return List of subject codes
     */
    public List<String> getSubjectCodes() {
        return new ArrayList<>(subjectCodes);
    }

    /**
     * Gets a copy of the notifications list to preserve encapsulation.
     * @return List of notification messages
     */
    public List<String> getNotifications() {
        return new ArrayList<>(notifications);
    }

    // Observer interface implementation

    /**
     * Called when new media is added to the library.
     * Checks if the student has any subjects related to the media and
     * sends a notification if there's a match.
     *
     * @param newMedia The media that was just added to the library
     */
    public void update(Media newMedia) {
        System.out.println("[STUDENT UPDATE] " + username + " received update for: " + newMedia.getTitle());
        System.out.println("[STUDENT UPDATE] " + username + "'s subjects: " + subjectCodes);
        System.out.println("[STUDENT UPDATE] Media subjects: " + newMedia.getSubjectCodes());

        // Check if this media is relevant to any of the student's subjects
        boolean isRelevant = false;

        for (String studentSubject : subjectCodes) {
            if (newMedia.hasSubjectCode(studentSubject)) {
                isRelevant = true;
                System.out.println("[STUDENT UPDATE] " + username + " MATCH found on subject: " + studentSubject);
                break;
            }
        }

        System.out.println("[STUDENT UPDATE] " + username + " interested: " + isRelevant);

        // Only notify if the media is relevant to this student
        if (isRelevant) {
            String notificationMessage = String.format(
                "[NOTIFICATION] %s: New media added: %s for subjects: %s",
                username,
                newMedia.getTitle(),
                newMedia.getSubjectCodes()
            );

            // Add to notification history
            notifications.add(notificationMessage);
            System.out.println("[STUDENT UPDATE] " + username + " notification added. Total now: " + notifications.size());

            // Print notification to console (simulating email/SMS notification)
            System.out.println(notificationMessage);
        }
    }

    @Override
    public String toString() {
        return String.format("Student: %s (%s) - %d subjects, %d notifications",
                            username, specialtyName, subjectCodes.size(), notifications.size());
    }
}