package main;

import models.*;
import factory.*;
import java.util.ArrayList;
import java.util.List;

/**
 * SampleDataGenerator provides utility methods to populate a library with diverse sample data.
 *
 * This class creates a variety of media objects (Documents, VideoSessions, OnlineQuizzes)
 * with different characteristics to facilitate testing of:
 * - Filtering by different criteria
 * - Statistics calculations
 * - Observer notifications
 * - Export functionality
 * - Subject and specialty associations
 *
 * The sample data includes media with varying access counts to test statistics sorting.
 */
public class SampleDataGenerator {

    /**
     * Populates the given library with 15 diverse sample media objects.
     * Each media item is linked to specific subjects and has preset access counts for testing.
     *
     * @param library The library to populate with sample data
     */
    public static void populateLibraryWithSampleData(Library library) {
        if (library == null) {
            System.err.println("ERROR: Cannot populate null library");
            return;
        }

        System.out.println("Populating library with sample data...");
        System.out.println("===========================================");

        // Computer Science / Informatique subjects
        createComputerScienceMedia(library);

        // Electronics subjects
        createElectronicsMedia(library);

        // Multi-subject media
        createMultiSubjectMedia(library);

        System.out.println("===========================================");
        System.out.println("Sample data population complete!");
        System.out.println("Total media added: " + library.getAllMedia().size());
    }

    /**
     * Creates sample media for Computer Science subjects (NFP121, NFA035, NFP107, etc.)
     */
    private static void createComputerScienceMedia(Library library) {
        System.out.println("Creating Computer Science media...");

        // Java Programming (NFP121)
        List<String> javaSubjects = createSubjectList("NFP121");
        Media javaDoc = new Document(
            "CS001",
            "Java Programming: A Comprehensive Guide",
            "Oracle Press",
            2024,
            "Complete guide covering Java fundamentals, OOP, collections, and streams",
            650,
            javaSubjects
        );
        simulateAccess(javaDoc, 45);
        library.addMedia(javaDoc);

        Media javaVideo = new VideoSession(
            "CS002",
            "Java OOP Masterclass",
            "Prof. Johnson",
            2024,
            "Deep dive into Object-Oriented Programming concepts in Java",
            180,
            javaSubjects
        );
        simulateAccess(javaVideo, 32);
        library.addMedia(javaVideo);

        Media javaQuiz = new OnlineQuiz(
            "CS003",
            "Java Fundamentals Assessment",
            "ISSAE Testing Center",
            2024,
            "Test your knowledge of core Java concepts",
            30,
            "Intermediate",
            javaSubjects
        );
        simulateAccess(javaQuiz, 18);
        library.addMedia(javaQuiz);

        // Database Systems (NFP107)
        List<String> dbSubjects = createSubjectList("NFP107");
        Media dbDoc = new Document(
            "CS004",
            "Database Design and Implementation",
            "Academic Press",
            2023,
            "Principles of relational database design, normalization, and SQL",
            480,
            dbSubjects
        );
        simulateAccess(dbDoc, 38);
        library.addMedia(dbDoc);

        Media dbVideo = new VideoSession(
            "CS005",
            "Advanced SQL Techniques",
            "Dr. Chen",
            2024,
            "Complex queries, optimization, and database performance tuning",
            150,
            dbSubjects
        );
        simulateAccess(dbVideo, 27);
        library.addMedia(dbVideo);

        // Web Development (NFA035)
        List<String> webSubjects = createSubjectList("NFA035");
        Media webDoc = new Document(
            "CS006",
            "Modern Web Development with HTML5 and CSS3",
            "WebDev Publishers",
            2024,
            "Comprehensive guide to responsive web design and modern standards",
            520,
            webSubjects
        );
        simulateAccess(webDoc, 41);
        library.addMedia(webDoc);

        // Software Engineering (NFP136)
        List<String> seSubjects = createSubjectList("NFP136");
        Media seQuiz = new OnlineQuiz(
            "CS007",
            "Software Engineering Principles Quiz",
            "ISSAE Faculty",
            2024,
            "Test your understanding of SDLC, design patterns, and best practices",
            45,
            "Advanced",
            seSubjects
        );
        simulateAccess(seQuiz, 22);
        library.addMedia(seQuiz);

        // Algorithms (NFP115)
        List<String> algoSubjects = createSubjectList("NFP115");
        Media algoDoc = new Document(
            "CS008",
            "Algorithms and Data Structures",
            "MIT Press",
            2023,
            "Comprehensive coverage of fundamental algorithms and complexity analysis",
            720,
            algoSubjects
        );
        simulateAccess(algoDoc, 51);
        library.addMedia(algoDoc);

        System.out.println("  Added " + 8 + " Computer Science media items");
    }

    /**
     * Creates sample media for Electronics subjects (ELE201, ELE205, etc.)
     */
    private static void createElectronicsMedia(Library library) {
        System.out.println("Creating Electronics media...");

        // Circuit Theory (ELE201)
        List<String> circuitSubjects = createSubjectList("ELE201");
        Media circuitDoc = new Document(
            "ELE001",
            "Fundamentals of Circuit Theory",
            "Electronics Press",
            2024,
            "Introduction to circuit analysis, Kirchhoff's laws, and network theorems",
            380,
            circuitSubjects
        );
        simulateAccess(circuitDoc, 29);
        library.addMedia(circuitDoc);

        // Digital Systems (ELE205)
        List<String> digitalSubjects = createSubjectList("ELE205");
        Media digitalVideo = new VideoSession(
            "ELE002",
            "Digital Logic and Design",
            "Prof. Williams",
            2024,
            "Boolean algebra, combinational and sequential circuits",
            120,
            digitalSubjects
        );
        simulateAccess(digitalVideo, 35);
        library.addMedia(digitalVideo);

        // Microprocessors (ELE210)
        List<String> microSubjects = createSubjectList("ELE210");
        Media microQuiz = new OnlineQuiz(
            "ELE003",
            "Microprocessor Architecture Quiz",
            "Engineering Dept",
            2024,
            "Test your knowledge of microprocessor fundamentals and assembly language",
            40,
            "Intermediate",
            microSubjects
        );
        simulateAccess(microQuiz, 16);
        library.addMedia(microQuiz);

        System.out.println("  Added " + 3 + " Electronics media items");
    }

    /**
     * Creates sample media that cover multiple subjects
     */
    private static void createMultiSubjectMedia(Library library) {
        System.out.println("Creating multi-subject media...");

        // Mathematics for both CS and Electronics
        List<String> mathSubjects = createSubjectList("MAT101", "NFP115");
        Media mathDoc = new Document(
            "MULTI001",
            "Applied Mathematics for Engineers",
            "Engineering Mathematics Inc",
            2023,
            "Linear algebra, calculus, and discrete mathematics applications",
            590,
            mathSubjects
        );
        simulateAccess(mathDoc, 44);
        library.addMedia(mathDoc);

        // Physics for Electronics
        List<String> physicsSubjects = createSubjectList("PHY201", "ELE201");
        Media physicsVideo = new VideoSession(
            "MULTI002",
            "Physics for Electrical Engineers",
            "Dr. Martinez",
            2024,
            "Electromagnetism, waves, and quantum mechanics fundamentals",
            160,
            physicsSubjects
        );
        simulateAccess(physicsVideo, 31);
        library.addMedia(physicsVideo);

        // Project Management (relevant to multiple programs)
        List<String> pmSubjects = createSubjectList("NFP136", "NFP107");
        Media pmDoc = new Document(
            "MULTI003",
            "Software Project Management",
            "Agile Publishing",
            2024,
            "Agile methodologies, Scrum, team collaboration, and project planning",
            420,
            pmSubjects
        );
        simulateAccess(pmDoc, 25);
        library.addMedia(pmDoc);

        // General research skills
        List<String> researchSubjects = createSubjectList("NFP136", "ELE210");
        Media researchQuiz = new OnlineQuiz(
            "MULTI004",
            "Research Methods and Ethics",
            "Academic Committee",
            2024,
            "Evaluate your understanding of research methodologies and academic integrity",
            35,
            "Beginner",
            researchSubjects
        );
        simulateAccess(researchQuiz, 12);
        library.addMedia(researchQuiz);

        System.out.println("  Added " + 4 + " multi-subject media items");
    }

    /**
     * Helper method to create a list of subject codes.
     * @param codes Variable number of subject codes
     * @return List containing the subject codes
     */
    private static List<String> createSubjectList(String... codes) {
        List<String> subjects = new ArrayList<>();
        for (String code : codes) {
            subjects.add(code);
        }
        return subjects;
    }

    /**
     * Simulates media access by incrementing the access count.
     * This helps create realistic test data with varying access statistics.
     *
     * @param media The media to simulate access for
     * @param count The number of times to access the media
     */
    private static void simulateAccess(Media media, int count) {
        for (int i = 0; i < count; i++) {
            media.incrementAccessCount();
        }
    }

    /**
     * Creates a minimal set of sample data for quick testing.
     * Only creates 5 media items with basic properties.
     *
     * @param library The library to populate
     */
    public static void populateMinimalSampleData(Library library) {
        if (library == null) {
            System.err.println("ERROR: Cannot populate null library");
            return;
        }

        System.out.println("Populating library with minimal sample data...");

        List<String> subjects1 = createSubjectList("NFP121");
        Media doc1 = new Document("MIN001", "Java Basics", "TechBooks", 2024,
                                   "Introduction to Java", 200, subjects1);
        library.addMedia(doc1);

        List<String> subjects2 = createSubjectList("NFP107");
        Media video1 = new VideoSession("MIN002", "SQL Tutorial", "Dr. Smith", 2024,
                                         "Learn SQL basics", 90, subjects2);
        library.addMedia(video1);

        List<String> subjects3 = createSubjectList("ELE201");
        Media quiz1 = new OnlineQuiz("MIN003", "Circuits Quiz", "Test Team", 2024,
                                      "Test your circuit knowledge", 20, "Beginner", subjects3);
        library.addMedia(quiz1);

        List<String> subjects4 = createSubjectList("NFA035");
        Media doc2 = new Document("MIN004", "HTML Guide", "WebPress", 2024,
                                   "HTML fundamentals", 150, subjects4);
        library.addMedia(doc2);

        List<String> subjects5 = createSubjectList("NFP115");
        Media video2 = new VideoSession("MIN005", "Algorithm Analysis", "Prof. Lee", 2024,
                                         "Understanding Big-O notation", 75, subjects5);
        library.addMedia(video2);

        System.out.println("Minimal sample data added: 5 media items");
    }
}
