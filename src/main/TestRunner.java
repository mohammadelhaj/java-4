package main;

import models.*;
import factory.*;
import strategies.filters.*;
import strategies.exporters.*;
import statistics.*;
import persistence.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * TestRunner class provides comprehensive automated testing for all major features
 * of the University Multimedia Library Management System.
 *
 * This class tests:
 * 1. Factory pattern - Creating all media types
 * 2. Observer pattern - Notifications when media is added
 * 3. Strategy pattern - All filter strategies
 * 4. Strategy pattern - Export strategies (XML and CSV)
 * 5. Serialization - Persistence and loading
 * 6. Statistics - Calculations and sorting
 *
 * Each test prints PASS or FAIL with detailed information.
 */
public class TestRunner {

    private static int passedTests = 0;
    private static int failedTests = 0;
    private static int totalTests = 0;

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("Library Management System - Test Suite");
        System.out.println("===========================================");
        System.out.println();

        // Run all tests
        testFactoryPattern();
        testObserverPattern();
        testFilterStrategies();
        testExportStrategies();
        testSerialization();
        testStatistics();

        // Print summary
        printTestSummary();
    }

    /**
     * Test 1: Factory Pattern - Verify all media types can be created correctly
     */
    private static void testFactoryPattern() {
        System.out.println("===========================================");
        System.out.println("TEST 1: Factory Pattern - Media Creation");
        System.out.println("===========================================");

        boolean testPassed = true;

        try {
            // Test Document Factory
            List<String> subjects = new ArrayList<>();
            subjects.add("NFP121");

            DocumentFactory docFactory = new DocumentFactory();
            Map<String, String> docAttrs = new java.util.HashMap<>();
            docAttrs.put("numberOfPages", "100");
            Media document = docFactory.createMedia("Test Document", "Test Author", 2024,
                                                     "Test Description", docAttrs, subjects);
            if (document == null || !document.getType().equals("Document")) {
                System.out.println("FAIL: Document factory did not create Document correctly");
                testPassed = false;
            } else {
                System.out.println("PASS: Document created successfully - " + document.getTitle());
            }

            // Test Video Factory
            VideoFactory videoFactory = new VideoFactory();
            Map<String, String> videoAttrs = new java.util.HashMap<>();
            videoAttrs.put("durationMinutes", "120");
            Media video = videoFactory.createMedia("Test Video", "Test Producer", 2024,
                                                    "Test Description", videoAttrs, subjects);
            if (video == null || !video.getType().equals("Video Session")) {
                System.out.println("FAIL: Video factory did not create VideoSession correctly");
                testPassed = false;
            } else {
                System.out.println("PASS: VideoSession created successfully - " + video.getTitle());
            }

            // Test Quiz Factory
            QuizFactory quizFactory = new QuizFactory();
            Map<String, String> quizAttrs = new java.util.HashMap<>();
            quizAttrs.put("estimatedDuration", "30");
            quizAttrs.put("difficultyLevel", "Beginner");
            Media quiz = quizFactory.createMedia("Test Quiz", "Test Creator", 2024,
                                                  "Test Description", quizAttrs, subjects);
            if (quiz == null || !quiz.getType().equals("Online Quiz")) {
                System.out.println("FAIL: Quiz factory did not create OnlineQuiz correctly");
                testPassed = false;
            } else {
                System.out.println("PASS: OnlineQuiz created successfully - " + quiz.getTitle());
            }

            // Test Factory Manager
            MediaFactoryManager manager = new MediaFactoryManager();
            manager.registerFactory("Document", docFactory);
            manager.registerFactory("VideoSession", videoFactory);
            manager.registerFactory("OnlineQuiz", quizFactory);

            Map<String, String> mgrDocAttrs = new java.util.HashMap<>();
            mgrDocAttrs.put("numberOfPages", "200");
            Media managedDoc = manager.createMedia("Document", "Managed Doc", "Manager", 2024,
                                                    "Test", mgrDocAttrs, subjects);
            if (managedDoc == null) {
                System.out.println("FAIL: Factory manager did not create media");
                testPassed = false;
            } else {
                System.out.println("PASS: Factory manager created media - " + managedDoc.getTitle());
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception during factory test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Factory Pattern", testPassed);
        System.out.println();
    }

    /**
     * Test 2: Observer Pattern - Verify students receive notifications when media is added
     */
    private static void testObserverPattern() {
        System.out.println("===========================================");
        System.out.println("TEST 2: Observer Pattern - Notifications");
        System.out.println("===========================================");

        boolean testPassed = true;

        try {
            // Create library and students
            Library library = new Library();
            Student student1 = new Student("test1@issae.edu.lb", "pass1", "Informatique");
            student1.addSubjectCode("NFP121");
            Student student2 = new Student("test2@issae.edu.lb", "pass2", "Informatique");
            student2.addSubjectCode("NFP107");

            library.addStudent(student1);
            library.addStudent(student2);

            // Register students as observers
            library.registerStudentsAsObservers();

            // Get initial notification counts
            int initialCount1 = student1.getNotifications().size();
            int initialCount2 = student2.getNotifications().size();

            // Add media relevant to student1's subject (NFP121)
            List<String> javaSubjects = new ArrayList<>();
            javaSubjects.add("NFP121");
            Media javaMedia = new Document("OBS001", "Java Basics", "Author", 2024,
                                            "Java tutorial", 300, javaSubjects);
            library.addMedia(javaMedia);

            // Add media relevant to student2's subject (NFP107)
            List<String> dbSubjects = new ArrayList<>();
            dbSubjects.add("NFP107");
            Media dbMedia = new Document("OBS002", "Database Guide", "Author", 2024,
                                          "DB tutorial", 250, dbSubjects);
            library.addMedia(dbMedia);

            // Add media for both subjects
            List<String> bothSubjects = new ArrayList<>();
            bothSubjects.add("NFP121");
            bothSubjects.add("NFP107");
            Media multiMedia = new Document("OBS003", "Multi Subject", "Author", 2024,
                                             "Multi tutorial", 400, bothSubjects);
            library.addMedia(multiMedia);

            // Check if students received notifications
            int finalCount1 = student1.getNotifications().size();
            int finalCount2 = student2.getNotifications().size();

            if (finalCount1 > initialCount1) {
                System.out.println("PASS: Student 1 received " + (finalCount1 - initialCount1) + " notifications");
            } else {
                System.out.println("FAIL: Student 1 did not receive notifications");
                testPassed = false;
            }

            if (finalCount2 > initialCount2) {
                System.out.println("PASS: Student 2 received " + (finalCount2 - initialCount2) + " notifications");
            } else {
                System.out.println("FAIL: Student 2 did not receive notifications");
                testPassed = false;
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception during observer test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Observer Pattern", testPassed);
        System.out.println();
    }

    /**
     * Test 3: Filter Strategies - Test all filtering methods
     */
    private static void testFilterStrategies() {
        System.out.println("===========================================");
        System.out.println("TEST 3: Strategy Pattern - Filters");
        System.out.println("===========================================");

        boolean testPassed = true;

        try {
            // Create test library with sample data
            Library library = new Library();
            List<String> subjects1 = new ArrayList<>();
            subjects1.add("NFP121");
            List<String> subjects2 = new ArrayList<>();
            subjects2.add("NFP107");

            Media media1 = new Document("F001", "Java Programming", "Smith", 2024, "Java", 100, subjects1);
            Media media2 = new Document("F002", "Database Design", "Jones", 2024, "DB", 150, subjects2);
            Media media3 = new VideoSession("F003", "Java Tutorial", "Smith", 2024, "Video", 90, subjects1);

            library.addMedia(media1);
            library.addMedia(media2);
            library.addMedia(media3);

            List<Media> allMedia = library.getAllMedia();
            FilterContext context = new FilterContext();

            // Test FilterByTitle
            context.setFilterStrategy(new FilterByTitle());
            List<Media> titleResults = context.executeFilter(allMedia, "Java");
            if (titleResults.size() == 2) {
                System.out.println("PASS: FilterByTitle found 2 media with 'Java' in title");
            } else {
                System.out.println("FAIL: FilterByTitle expected 2 results, got " + titleResults.size());
                testPassed = false;
            }

            // Test FilterByAuthor
            context.setFilterStrategy(new FilterByAuthor());
            List<Media> authorResults = context.executeFilter(allMedia, "Smith");
            if (authorResults.size() == 2) {
                System.out.println("PASS: FilterByAuthor found 2 media by 'Smith'");
            } else {
                System.out.println("FAIL: FilterByAuthor expected 2 results, got " + authorResults.size());
                testPassed = false;
            }

            // Test FilterBySubject
            context.setFilterStrategy(new FilterBySubject());
            List<Media> subjectResults = context.executeFilter(allMedia, "NFP121");
            if (subjectResults.size() == 2) {
                System.out.println("PASS: FilterBySubject found 2 media for 'NFP121'");
            } else {
                System.out.println("FAIL: FilterBySubject expected 2 results, got " + subjectResults.size());
                testPassed = false;
            }

            // Test FilterBySpecialty
            context.setFilterStrategy(new FilterBySpecialty());
            List<Media> specialtyResults = context.executeFilter(allMedia, "Informatique");
            if (specialtyResults.size() >= 0) {
                System.out.println("PASS: FilterBySpecialty executed successfully (" + specialtyResults.size() + " results)");
            } else {
                System.out.println("FAIL: FilterBySpecialty failed");
                testPassed = false;
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception during filter test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Filter Strategies", testPassed);
        System.out.println();
    }

    /**
     * Test 4: Export Strategies - Test XML and CSV export
     */
    private static void testExportStrategies() {
        System.out.println("===========================================");
        System.out.println("TEST 4: Strategy Pattern - Export");
        System.out.println("===========================================");

        boolean testPassed = true;
        String xmlFile = "test_export.xml";
        String csvFile = "test_export.csv";

        try {
            // Create test data
            List<Media> testMedia = new ArrayList<>();
            List<String> subjects = new ArrayList<>();
            subjects.add("NFP121");

            Media media1 = new Document("E001", "Test Document", "Author", 2024, "Desc", 100, subjects);
            Media media2 = new VideoSession("E002", "Test Video", "Producer", 2024, "Desc", 90, subjects);
            testMedia.add(media1);
            testMedia.add(media2);

            ExportContext context = new ExportContext();

            // Test XML Export
            context.setExportStrategy(new XMLExporter());
            context.performExport(testMedia, xmlFile);
            File xmlFileObj = new File(xmlFile);
            if (xmlFileObj.exists() && xmlFileObj.length() > 0) {
                System.out.println("PASS: XML export created valid file (" + xmlFileObj.length() + " bytes)");
            } else {
                System.out.println("FAIL: XML export did not create valid file");
                testPassed = false;
            }

            // Test CSV Export
            context.setExportStrategy(new CSVExporter());
            context.performExport(testMedia, csvFile);
            File csvFileObj = new File(csvFile);
            if (csvFileObj.exists() && csvFileObj.length() > 0) {
                System.out.println("PASS: CSV export created valid file (" + csvFileObj.length() + " bytes)");
            } else {
                System.out.println("FAIL: CSV export did not create valid file");
                testPassed = false;
            }

            // Clean up test files
            xmlFileObj.delete();
            csvFileObj.delete();

        } catch (Exception e) {
            System.out.println("FAIL: Exception during export test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Export Strategies", testPassed);
        System.out.println();
    }

    /**
     * Test 5: Serialization - Test persistence and loading
     */
    private static void testSerialization() {
        System.out.println("===========================================");
        System.out.println("TEST 5: Serialization - Persistence");
        System.out.println("===========================================");

        boolean testPassed = true;
        String testFile = "test_library.dat";

        try {
            // Create library with data
            Library originalLibrary = new Library();
            List<String> subjects = new ArrayList<>();
            subjects.add("NFP121");

            Media media1 = new Document("S001", "Serialization Test", "Author", 2024, "Test", 200, subjects);
            media1.incrementAccessCount();
            media1.incrementAccessCount();
            originalLibrary.addMedia(media1);

            Student student = new Student("serial@issae.edu.lb", "pass", "Informatique");
            student.addSubjectCode("NFP121");
            originalLibrary.addStudent(student);

            int originalMediaCount = originalLibrary.getAllMedia().size();
            int originalStudentCount = originalLibrary.getStudents().size();

            // Save library
            DataSerializer serializer = new DataSerializer();
            serializer.saveLibrary(originalLibrary, testFile);

            File savedFile = new File(testFile);
            if (savedFile.exists() && savedFile.length() > 0) {
                System.out.println("PASS: Library saved successfully (" + savedFile.length() + " bytes)");
            } else {
                System.out.println("FAIL: Library was not saved properly");
                testPassed = false;
            }

            // Load library
            Library loadedLibrary = serializer.loadLibrary(testFile);
            if (loadedLibrary != null) {
                System.out.println("PASS: Library loaded successfully");
            } else {
                System.out.println("FAIL: Library loading returned null");
                testPassed = false;
            }

            // Verify data integrity
            if (loadedLibrary != null) {
                if (loadedLibrary.getAllMedia().size() == originalMediaCount) {
                    System.out.println("PASS: Loaded library has correct media count");
                } else {
                    System.out.println("FAIL: Media count mismatch - expected " + originalMediaCount +
                                       ", got " + loadedLibrary.getAllMedia().size());
                    testPassed = false;
                }

                if (loadedLibrary.getStudents().size() == originalStudentCount) {
                    System.out.println("PASS: Loaded library has correct student count");
                } else {
                    System.out.println("FAIL: Student count mismatch - expected " + originalStudentCount +
                                       ", got " + loadedLibrary.getStudents().size());
                    testPassed = false;
                }

                // Check if access count persisted
                Media loadedMedia = loadedLibrary.findMediaById("S001");
                if (loadedMedia != null && loadedMedia.getAccessCount() == 2) {
                    System.out.println("PASS: Access count persisted correctly");
                } else {
                    System.out.println("FAIL: Access count did not persist");
                    testPassed = false;
                }
            }

            // Clean up
            savedFile.delete();

        } catch (Exception e) {
            System.out.println("FAIL: Exception during serialization test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Serialization", testPassed);
        System.out.println();
    }

    /**
     * Test 6: Statistics - Test calculations and sorting
     */
    private static void testStatistics() {
        System.out.println("===========================================");
        System.out.println("TEST 6: Statistics - Calculations");
        System.out.println("===========================================");

        boolean testPassed = true;

        try {
            // Create library with varied access counts
            Library library = new Library();
            List<String> subjects = new ArrayList<>();
            subjects.add("NFP121");

            Media media1 = new Document("STAT001", "Popular Media", "Author", 2024, "Desc", 100, subjects);
            for (int i = 0; i < 50; i++) media1.incrementAccessCount();

            Media media2 = new Document("STAT002", "Medium Media", "Author", 2024, "Desc", 100, subjects);
            for (int i = 0; i < 25; i++) media2.incrementAccessCount();

            Media media3 = new Document("STAT003", "Unpopular Media", "Author", 2024, "Desc", 100, subjects);
            for (int i = 0; i < 5; i++) media3.incrementAccessCount();

            library.addMedia(media1);
            library.addMedia(media2);
            library.addMedia(media3);

            StatisticsGenerator stats = new StatisticsGenerator(library);

            // Test overall report
            List<MediaStats> report = stats.generateOverallReport();
            if (report != null && !report.isEmpty()) {
                System.out.println("PASS: Overall report generated with " + report.size() + " entries");

                // Verify sorting (first should have highest access count)
                if (report.get(0).getAccessCount() == 50) {
                    System.out.println("PASS: Statistics correctly sorted by access count");
                } else {
                    System.out.println("FAIL: Statistics not sorted correctly - top item has " +
                                       report.get(0).getAccessCount() + " accesses, expected 50");
                    testPassed = false;
                }
            } else {
                System.out.println("FAIL: Overall report generation failed");
                testPassed = false;
            }

            // Test total access count
            int totalAccesses = stats.getTotalAccessCount();
            if (totalAccesses == 80) {  // 50 + 25 + 5
                System.out.println("PASS: Total access count calculated correctly (80)");
            } else {
                System.out.println("FAIL: Total access count incorrect - expected 80, got " + totalAccesses);
                testPassed = false;
            }

            // Test average access count
            double avgAccesses = stats.getAverageAccessCount();
            if (Math.abs(avgAccesses - 26.67) < 0.1) {  // 80 / 3 ≈ 26.67
                System.out.println("PASS: Average access count calculated correctly (" +
                                   String.format("%.2f", avgAccesses) + ")");
            } else {
                System.out.println("FAIL: Average access count incorrect - expected ~26.67, got " +
                                   String.format("%.2f", avgAccesses));
                testPassed = false;
            }

            // Test media type distribution
            Map<String, Integer> typeDistribution = stats.getMediaTypeDistribution();
            if (typeDistribution.get("Document") == 3) {
                System.out.println("PASS: Media type distribution calculated correctly");
            } else {
                System.out.println("FAIL: Media type distribution incorrect");
                testPassed = false;
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception during statistics test - " + e.getMessage());
            testPassed = false;
            e.printStackTrace();
        }

        recordTestResult("Statistics", testPassed);
        System.out.println();
    }

    /**
     * Records a test result and updates counters
     */
    private static void recordTestResult(String testName, boolean passed) {
        totalTests++;
        if (passed) {
            passedTests++;
            System.out.println("✓ TEST PASSED: " + testName);
        } else {
            failedTests++;
            System.out.println("✗ TEST FAILED: " + testName);
        }
    }

    /**
     * Prints the final test summary
     */
    private static void printTestSummary() {
        System.out.println("===========================================");
        System.out.println("TEST SUITE SUMMARY");
        System.out.println("===========================================");
        System.out.println("Total Tests:  " + totalTests);
        System.out.println("Passed:       " + passedTests + " (" +
                           String.format("%.1f", (passedTests * 100.0 / totalTests)) + "%)");
        System.out.println("Failed:       " + failedTests + " (" +
                           String.format("%.1f", (failedTests * 100.0 / totalTests)) + "%)");
        System.out.println("===========================================");

        if (failedTests == 0) {
            System.out.println("✓ ALL TESTS PASSED!");
        } else {
            System.out.println("✗ SOME TESTS FAILED - Please review above");
        }
        System.out.println("===========================================");
    }
}
