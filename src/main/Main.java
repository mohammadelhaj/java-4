package main;

import models.*;
import gui.LoginFrame;
import persistence.*;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.util.List;

/**
 * Main class for the University Multimedia Library Management System.
 * Initializes the library, loads student data, and starts the GUI.
 */
public class Main {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Use default look and feel if system L&F is not available
        }

        SwingUtilities.invokeLater(() -> {
            System.out.println("=== University Multimedia Library Management System ===");
            System.out.println("Initializing library and loading data...");

            // Create a new library
            Library library = new Library();

            // Load student data from XML
            loadStudentData(library);

            // Load saved library data if it exists
            loadLibraryData(library);

            // Add some sample media for demonstration
            addSampleMedia(library);

            System.out.println("Library initialization complete: " + library);
            System.out.println("Starting GUI...");

            // Start the GUI
            new LoginFrame(library).setVisible(true);
        });
    }

    private static void loadStudentData(Library library) {
        XMLStudentLoader xmlLoader = new XMLStudentLoader();
        String xmlFilePath = "universite.xml";

        List<Student> loadedStudents = xmlLoader.loadStudents(xmlFilePath);
        System.out.println("Loaded " + loadedStudents.size() + " students from XML");

        for (Student student : loadedStudents) {
            library.addStudent(student);
        }

        // CRITICAL: Register students as observers for the Observer pattern!
        System.out.println("\n=== REGISTERING OBSERVERS ===");
        library.registerStudentsAsObservers();
        System.out.println("VERIFICATION: Library now has " + library.getObserverCount() + " observers registered\n");

        if (!loadedStudents.isEmpty()) {
            library.populateSpecialtiesFromStudents();
        }
    }

    private static void loadLibraryData(Library library) {
        DataSerializer serializer = new DataSerializer();
        String libraryFilename = "library_data.dat";

        Library savedLibrary = serializer.loadLibrary(libraryFilename);
        if (savedLibrary != null) {
            // Copy media from saved library
            for (Media media : savedLibrary.getAllMedia()) {
                library.addMedia(media);
            }
            System.out.println("Loaded saved library data with " + savedLibrary.getAllMedia().size() + " media items");
        } else {
            System.out.println("No saved library data found, starting with empty media collection");
        }
    }

    private static void addSampleMedia(Library library) {
        System.out.println("Adding sample media for demonstration...");

        // Add some sample media with subject codes for testing
        try {
            // Java-related media
            List<String> javaSubjects = new java.util.ArrayList<>();
            javaSubjects.add("NFP121");

            Document javaDoc = new Document(
                "SAMPLE001", "Java Programming Guide", "Tech Publications", 2024,
                "Comprehensive guide to Java programming for NFP121", 450, javaSubjects);

            VideoSession javaVideo = new VideoSession(
                "SAMPLE002", "Object-Oriented Programming Lecture", "Dr. Smith", 2024,
                "Introduction to OOP concepts", 90, javaSubjects);

            // Database-related media
            List<String> dbSubjects = new java.util.ArrayList<>();
            dbSubjects.add("NFP107");

            Document dbDoc = new Document(
                "SAMPLE003", "Database Design Principles", "DB Academy", 2024,
                "Essential database design concepts", 300, dbSubjects);

            OnlineQuiz dbQuiz = new OnlineQuiz(
                "SAMPLE004", "SQL Fundamentals Quiz", "Academic Team", 2024,
                "Test your SQL knowledge", 45, "Intermediate", dbSubjects);

            // Multi-subject media
            List<String> multiSubjects = new java.util.ArrayList<>();
            multiSubjects.add("NFP121");
            multiSubjects.add("NFP115");

            VideoSession multiVideo = new VideoSession(
                "SAMPLE005", "Software Engineering Practices", "Engineering Dept", 2024,
                "Best practices for software development", 120, multiSubjects);

            // Add to library
            library.addMedia(javaDoc);
            library.addMedia(javaVideo);
            library.addMedia(dbDoc);
            library.addMedia(dbQuiz);
            library.addMedia(multiVideo);

            System.out.println("Added " + 5 + " sample media items");

        } catch (Exception e) {
            System.err.println("Error adding sample media: " + e.getMessage());
        }
    }
}