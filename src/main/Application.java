package main;

import models.*;
import gui.LoginFrame;
import persistence.*;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.util.List;

/**
 * Application class - Main entry point for the University Multimedia Library Management System.
 *
 * <p><b>Purpose:</b> Orchestrates the initialization and startup of the entire library system,
 * integrating all design patterns and components into a cohesive application.</p>
 *
 * <p><b>Design Patterns Used:</b></p>
 * <ul>
 *   <li><b>Observer Pattern:</b> Students are registered as observers of the library to receive
 *       notifications when new media is added</li>
 *   <li><b>Serialization Pattern:</b> Library state is persisted using Java serialization with
 *       automatic save on shutdown</li>
 * </ul>
 *
 * <p><b>Initialization Sequence:</b></p>
 * <ol>
 *   <li>Load students from universite.xml using XMLStudentLoader</li>
 *   <li>Load existing library from library.dat or create new Library</li>
 *   <li>Add loaded students to the library</li>
 *   <li>Register students as observers (Observer Pattern)</li>
 *   <li>Populate specialty hierarchy from student enrollment data</li>
 *   <li>Setup shutdown hook for automatic data persistence</li>
 *   <li>Launch GUI with LoginFrame</li>
 * </ol>
 *
 * <p><b>Key Features:</b></p>
 * <ul>
 *   <li>Auto-save on exit ensures no data loss</li>
 *   <li>Thread-safe GUI initialization using SwingUtilities.invokeLater</li>
 *   <li>Comprehensive error handling with user-friendly messages</li>
 *   <li>System Look and Feel for native platform appearance</li>
 * </ul>
 *
 * @author ISSAE University
 * @version 1.0
 * @since 2024
 */
public class Application {
    private static final String LIBRARY_DATA_FILE = "library.dat";
    private static final String STUDENTS_XML_FILE = "universite.xml";
    private static Library library;

    public static void main(String[] args) {
        // Set system look and feel for better UI appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Use default look and feel if system L&F is not available
            System.out.println("Using default Look and Feel");
        }

        // Initialize application on Event Dispatch Thread (EDT) for thread safety
        SwingUtilities.invokeLater(() -> {
            System.out.println("===========================================");
            System.out.println("University Multimedia Library System");
            System.out.println("===========================================");
            System.out.println();

            try {
                // Step 1: Load students from XML
                List<Student> students = loadStudentsFromXML();

                // Step 2: Load existing library or create new one
                library = loadOrCreateLibrary();

                // Step 3: Add students to library
                addStudentsToLibrary(students);

                // Step 4: Register students as observers
                registerStudentsAsObservers();

                // Step 5: Populate specialties from students
                populateSpecialties();

                // Step 6: Setup auto-save on exit
                setupShutdownHook();

                // Step 7: Show login frame
                showLoginFrame();

                System.out.println();
                System.out.println("===========================================");
                System.out.println("Application initialized successfully!");
                System.out.println("===========================================");

            } catch (Exception e) {
                System.err.println("FATAL ERROR: Failed to initialize application");
                e.printStackTrace();
                System.exit(1);
            }
        });
    }

    /**
     * Loads students from the XML file using XMLStudentLoader.
     *
     * <p>Parses the universite.xml file which contains student data organized by specialty.
     * Each student has a username, password, and list of subject codes they are enrolled in.</p>
     *
     * @return List of Student objects loaded from XML file. Empty list if file not found or parsing fails.
     */
    private static List<Student> loadStudentsFromXML() {
        System.out.println("Step 1: Loading students from XML...");
        XMLStudentLoader xmlLoader = new XMLStudentLoader();
        List<Student> students = xmlLoader.loadStudents(STUDENTS_XML_FILE);

        if (students.isEmpty()) {
            System.err.println("WARNING: No students loaded from XML file!");
            System.err.println("Please check if '" + STUDENTS_XML_FILE + "' exists and is valid.");
        } else {
            System.out.println("SUCCESS: Loaded " + students.size() + " students");
        }

        System.out.println();
        return students;
    }

    /**
     * Loads existing library from file, or creates a new one if file doesn't exist.
     *
     * <p>Uses DataSerializer to deserialize library.dat binary file containing the complete
     * library state including all media, students, and specialties. If the file doesn't exist
     * or cannot be loaded, creates a new empty Library instance.</p>
     *
     * <p><b>IMPORTANT:</b> After loading, we clear old students and observers from the library.
     * Students should always come fresh from universite.xml, not from the serialized file.
     * This prevents duplicate students and ensures the Observer pattern works with current student objects.</p>
     *
     * @return The loaded Library object if file exists and is valid, otherwise a new empty Library
     */
    private static Library loadOrCreateLibrary() {
        System.out.println("Step 2: Loading library data...");
        DataSerializer serializer = new DataSerializer();

        Library loadedLibrary;
        if (serializer.libraryFileExists(LIBRARY_DATA_FILE)) {
            System.out.println("Found existing library file: " + LIBRARY_DATA_FILE);
            loadedLibrary = serializer.loadLibrary(LIBRARY_DATA_FILE);

            // CRITICAL FIX: Clear old students and observers from loaded library
            // Students must come from universite.xml to ensure fresh objects for Observer pattern
            int oldStudents = loadedLibrary.getStudents().size();
            int oldObservers = loadedLibrary.getObserverCount();

            System.out.println("Clearing " + oldStudents + " old students and " + oldObservers + " old observers from loaded library");
            loadedLibrary.clearStudents();
            loadedLibrary.clearObservers();
            System.out.println("✓ Students and observers cleared - will reload from XML");
        } else {
            System.out.println("No existing library file found, creating new library");
            loadedLibrary = new Library();
        }

        System.out.println("Library state: " + loadedLibrary);
        System.out.println();
        return loadedLibrary;
    }

    /**
     * Adds loaded students to the library.
     *
     * <p>Iterates through the provided student list and adds each to the library's
     * student collection. These students will be available for login and will be
     * registered as observers in the next step.</p>
     *
     * @param students List of Student objects to add to the library. Must not be null.
     */
    private static void addStudentsToLibrary(List<Student> students) {
        System.out.println("Step 3: Adding students to library...");

        int addedCount = 0;
        for (Student student : students) {
            library.addStudent(student);
            addedCount++;
        }

        System.out.println("Added " + addedCount + " students to library");
        System.out.println();
    }

    /**
     * Registers all students as observers to receive notifications when new media is added.
     *
     * <p><b>Observer Pattern Implementation:</b> This method implements the Observer pattern
     * by attaching all Student objects (which implement the Observer interface) to the Library
     * (which implements the Subject interface). When media is added to the library via
     * library.addMedia(), the library automatically calls notifyObservers() which triggers
     * the update() method on each registered student observer.</p>
     *
     * <p><b>How it works:</b></p>
     * <ol>
     *   <li>Library.registerStudentsAsObservers() iterates through all students</li>
     *   <li>Each student is attached to the library using library.attach(student)</li>
     *   <li>When library.addMedia(media) is called, library.notifyObservers(media) is invoked</li>
     *   <li>Each student's update(media) method is called with the new media</li>
     *   <li>Students check if media matches their subject interests and add notification if relevant</li>
     * </ol>
     */
    private static void registerStudentsAsObservers() {
        System.out.println("Step 4: Registering students as observers...");
        library.registerStudentsAsObservers();

        // VERIFICATION: Confirm observers were registered correctly
        int observerCount = library.getObserverCount();
        int studentCount = library.getStudents().size();

        System.out.println("✓ All students registered to receive media notifications");
        System.out.println("VERIFICATION: Library has " + observerCount + " observers registered (expected: " + studentCount + ")");

        if (observerCount != studentCount) {
            System.err.println("WARNING: Observer count doesn't match student count!");
        }

        System.out.println();
    }

    /**
     * Populates specialties and subjects from loaded student data.
     * This creates the specialty hierarchy automatically based on student enrollments.
     */
    private static void populateSpecialties() {
        System.out.println("Step 5: Populating specialties from students...");
        library.populateSpecialtiesFromStudents();
        System.out.println();
    }

    /**
     * Sets up a shutdown hook to automatically save the library data when the application exits.
     * This ensures data persistence even if the user closes the application without explicitly saving.
     */
    private static void setupShutdownHook() {
        System.out.println("Step 6: Setting up auto-save on exit...");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println();
            System.out.println("===========================================");
            System.out.println("Application shutting down...");
            System.out.println("Auto-saving library data...");

            try {
                DataSerializer serializer = new DataSerializer();
                serializer.saveLibrary(library, LIBRARY_DATA_FILE);
                System.out.println("Library data saved successfully to " + LIBRARY_DATA_FILE);
            } catch (Exception e) {
                System.err.println("ERROR: Failed to auto-save library data: " + e.getMessage());
                e.printStackTrace();
            }

            System.out.println("Goodbye!");
            System.out.println("===========================================");
        }));

        System.out.println("Auto-save configured for: " + LIBRARY_DATA_FILE);
        System.out.println();
    }

    /**
     * Shows the login frame to start the GUI interface.
     */
    private static void showLoginFrame() {
        System.out.println("Step 7: Launching GUI...");
        LoginFrame loginFrame = new LoginFrame(library);
        loginFrame.setVisible(true);
        System.out.println("Login frame displayed");
    }

    /**
     * Gets the library instance. Useful for testing or external access.
     * @return The library instance, or null if not initialized
     */
    public static Library getLibrary() {
        return library;
    }
}
