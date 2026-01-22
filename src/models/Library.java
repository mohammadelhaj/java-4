package models;

import observers.Observer;
import observers.Subject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Library class serves as the main container for the entire library system.
 * It manages all media, students, and specialties in the university library.
 * This class is Serializable for persistence functionality.
 *
 * Implements Subject interface from Observer pattern to notify interested
 * parties (students) when new media is added to the library.
 *
 * Observer Pattern Benefits:
 * - Library doesn't need to know concrete observer classes
 * - Loose coupling between Library and notification recipients
 * - Easy to add new types of observers without modifying Library
 * - Dynamic subscription/unsubscription of observers at runtime
 */
public class Library implements Serializable, Subject {
    private static final long serialVersionUID = 1L;

    private ArrayList<Media> allMedia;
    private ArrayList<Student> students;
    private ArrayList<Specialty> specialties;
    private ArrayList<Observer> observers;

    public Library() {
        this.allMedia = new ArrayList<>();
        this.students = new ArrayList<>();
        this.specialties = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    /**
     * Adds a media object to the library.
     * Notifies all registered observers after successfully adding the media.
     * @param media The media to add
     */
    public void addMedia(Media media) {
        if (media != null && !allMedia.contains(media)) {
            allMedia.add(media);
            notifyObservers(media);
        }
    }

    /**
     * Removes a media object from the library.
     * @param media The media to remove
     * @return true if the media was removed, false otherwise
     */
    public boolean removeMedia(Media media) {
        return allMedia.remove(media);
    }

    /**
     * Finds a media object by its ID.
     * @param id The ID to search for
     * @return The media if found, null otherwise
     */
    public Media findMediaById(String id) {
        for (Media media : allMedia) {
            if (media.getId().equals(id)) {
                return media;
            }
        }
        return null;
    }

    /**
     * Gets a copy of all media to preserve encapsulation.
     * @return List of all media
     */
    public List<Media> getAllMedia() {
        return new ArrayList<>(allMedia);
    }

    /**
     * Adds a student to the library system.
     * @param student The student to add
     */
    public void addStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
        }
    }

    /**
     * Adds a specialty to the library system.
     * @param specialty The specialty to add
     */
    public void addSpecialty(Specialty specialty) {
        if (specialty != null && !specialties.contains(specialty)) {
            specialties.add(specialty);
        }
    }

    /**
     * Gets a copy of all students to preserve encapsulation.
     * @return List of all students
     */
    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Finds a student by username.
     * Returns the actual Student object (not a copy) so that
     * notifications added by the Observer pattern are accessible.
     * @param username The username to search for
     * @return The actual Student object if found, null otherwise
     */
    public Student findStudentByUsername(String username) {
        if (username == null) {
            return null;
        }
        for (Student student : students) {
            if (student.getUsername().equals(username)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Gets a copy of all specialties to preserve encapsulation.
     * @return List of all specialties
     */
    public List<Specialty> getSpecialties() {
        return new ArrayList<>(specialties);
    }

    /**
     * Registers all students in the library as observers.
     * This is a convenience method to automatically subscribe all students
     * to media addition notifications.
     */
    public void registerStudentsAsObservers() {
        System.out.println("[REGISTRATION] Starting to register students as observers");
        System.out.println("[REGISTRATION] Total students in library: " + students.size());
        System.out.println("[REGISTRATION] Current observers count: " + observers.size());

        int registered = 0;
        for (Student student : students) {
            attach(student);
            registered++;
            System.out.println("[REGISTRATION] Registered: " + student.getUsername() + " (subjects: " + student.getSubjectCodes() + ")");
        }

        System.out.println("[REGISTRATION] Completed! " + registered + " students registered");
        System.out.println("[REGISTRATION] Total observers now: " + observers.size());
    }

    /**
     * Gets the number of registered observers.
     * @return The number of observers currently registered
     */
    public int getObserverCount() {
        return observers.size();
    }

    /**
     * Clears all students from the library.
     * This is useful when reloading students from XML to avoid duplicates.
     */
    public void clearStudents() {
        students.clear();
    }

    /**
     * Clears all observers from the library.
     * This is useful when re-registering observers.
     */
    public void clearObservers() {
        observers.clear();
    }

    /**
     * Helper method to determine which subjects a media item belongs to.
     * @param media The media to check
     * @return List of subject codes that this media belongs to
     */
    public List<String> getSubjectsForMedia(Media media) {
        if (media == null) {
            return new ArrayList<String>();
        }
        return media.getSubjectCodes();
    }

    /**
     * Gets all media items that belong to a specific subject code.
     * @param subjectCode The subject code to filter by
     * @return List of media that belong to the specified subject
     */
    public List<Media> getMediaForSubject(String subjectCode) {
        List<Media> result = new ArrayList<Media>();
        if (subjectCode == null || subjectCode.trim().isEmpty()) {
            return result;
        }

        for (Media media : allMedia) {
            if (media.hasSubjectCode(subjectCode)) {
                result.add(media);
            }
        }
        return result;
    }

    /**
     * Gets all media items that belong to any subject within a specialty.
     * @param specialtyName The specialty name to filter by
     * @return List of media that belong to subjects within the specified specialty
     */
    public List<Media> getMediaForSpecialty(String specialtyName) {
        List<Media> result = new ArrayList<Media>();
        if (specialtyName == null || specialtyName.trim().isEmpty()) {
            return result;
        }

        // Find the specialty and get all its subject codes
        List<String> specialtySubjectCodes = new ArrayList<String>();
        for (Specialty specialty : specialties) {
            if (specialty.getName().equals(specialtyName)) {
                for (models.Subject subject : specialty.getSubjects()) {
                    specialtySubjectCodes.add(subject.getCode());
                }
                break;
            }
        }

        // Find media that belongs to any of these subjects
        for (Media media : allMedia) {
            for (String subjectCode : specialtySubjectCodes) {
                if (media.hasSubjectCode(subjectCode)) {
                    result.add(media);
                    break; // Found a match, no need to check other subjects for this media
                }
            }
        }
        return result;
    }

    // Subject interface implementation

    /**
     * Attaches an observer to receive notifications about media additions.
     * @param observer The observer to be added to the notification list
     */
    public void attach(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Detaches an observer from receiving notifications.
     * @param observer The observer to be removed from the notification list
     */
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers about a new media addition.
     * This method is called automatically when media is added to the library.
     * @param media The media that was added
     */
    public void notifyObservers(Media media) {
        System.out.println("\n[OBSERVER PATTERN] Notifying " + observers.size() + " observers about: " + media.getTitle());
        System.out.println("[OBSERVER PATTERN] Media subjects: " + media.getSubjectCodes());
        for (Observer observer : observers) {
            observer.update(media);
        }
        System.out.println("[OBSERVER PATTERN] Notification complete\n");
    }

    /**
     * Analyzes all loaded students and automatically creates Specialty and Subject objects
     * based on the students' specialty names and subject codes.
     *
     * This method:
     * 1. Groups students by their specialty names
     * 2. Creates Specialty objects for unique specialty names
     * 3. Collects all subject codes within each specialty
     * 4. Creates Subject objects for unique subject codes
     * 5. Links subjects to their respective specialties
     *
     * This automated organization helps maintain the hierarchical structure:
     * Library -> Specialties -> Subjects -> Media
     */
    public void populateSpecialtiesFromStudents() {
        System.out.println("Populating specialties and subjects from student data...");

        // Clear existing specialties to rebuild from students
        specialties.clear();

        // Group students by specialty and collect subject codes
        Map<String, Set<String>> specialtyToSubjects = new HashMap<String, Set<String>>();

        for (Student student : students) {
            String specialtyName = student.getSpecialtyName();
            if (specialtyName != null && !specialtyName.trim().isEmpty()) {

                // Create set for this specialty if it doesn't exist
                if (!specialtyToSubjects.containsKey(specialtyName)) {
                    specialtyToSubjects.put(specialtyName, new HashSet<String>());
                }

                // Add all subject codes from this student
                Set<String> subjectCodes = specialtyToSubjects.get(specialtyName);
                for (String subjectCode : student.getSubjectCodes()) {
                    if (subjectCode != null && !subjectCode.trim().isEmpty()) {
                        subjectCodes.add(subjectCode);
                    }
                }
            }
        }

        System.out.println("Found " + specialtyToSubjects.size() + " unique specialties");

        // Create Specialty and Subject objects
        for (Map.Entry<String, Set<String>> entry : specialtyToSubjects.entrySet()) {
            String specialtyName = entry.getKey();
            Set<String> subjectCodes = entry.getValue();

            // Create new specialty
            Specialty specialty = new Specialty(specialtyName);

            // Create subjects for this specialty
            for (String subjectCode : subjectCodes) {
                models.Subject subject = new models.Subject(subjectCode);
                specialty.addSubject(subject);
            }

            // Add specialty to library
            addSpecialty(specialty);

            System.out.println("✓ Created specialty '" + specialtyName + "' with " +
                             subjectCodes.size() + " subjects: " + subjectCodes);
        }

        System.out.println("✓ Specialty population completed");
        System.out.println("  Total specialties: " + specialties.size());
        System.out.println("  Total subjects across all specialties: " + getTotalSubjectCount());
    }

    /**
     * Counts the total number of subjects across all specialties.
     * @return The total number of subjects
     */
    private int getTotalSubjectCount() {
        int totalSubjects = 0;
        for (Specialty specialty : specialties) {
            totalSubjects += specialty.getSubjects().size();
        }
        return totalSubjects;
    }

    @Override
    public String toString() {
        return String.format("Library: %d media, %d students, %d specialties, %d observers",
                            allMedia.size(), students.size(), specialties.size(), observers.size());
    }
}