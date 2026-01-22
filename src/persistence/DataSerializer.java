package persistence;

import models.Library;
import java.io.*;

/**
 * DataSerializer class provides binary serialization and deserialization
 * functionality for the Library object and its complete state.
 *
 * This class handles:
 * - Binary serialization of the entire Library object including all media, students, and specialties
 * - Deserialization with robust error handling for file I/O and data corruption
 * - Graceful fallback to empty Library when files are missing or corrupted
 *
 * Benefits of binary serialization:
 * - Fast and efficient for complex object graphs
 * - Preserves object relationships and references
 * - Maintains data types and structure automatically
 * - Smaller file size compared to text-based formats
 *
 * Usage:
 *   DataSerializer serializer = new DataSerializer();
 *   serializer.saveLibrary(library, "library.dat");
 *   Library loadedLibrary = serializer.loadLibrary("library.dat");
 */
public class DataSerializer {

    /**
     * Saves the complete Library object to a binary file using Java serialization.
     * This includes all media items, students, specialties, and observer relationships.
     *
     * @param library The Library object to serialize and save
     * @param filename The target filename for the binary data file
     * @throws IllegalArgumentException if library is null or filename is invalid
     * @throws IOException if file writing fails
     */
    public void saveLibrary(Library library, String filename) throws IOException {
        // Input validation
        if (library == null) {
            throw new IllegalArgumentException("Library object cannot be null");
        }
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }

        System.out.println("Saving library to binary file: " + filename);

        // Use try-with-resources to ensure proper file closure
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {

            // Serialize the entire library object
            objectOut.writeObject(library);
            objectOut.flush();

            System.out.println("✓ Library saved successfully");
            System.out.println("  File: " + filename);
            System.out.println("  Library state: " + library.toString());

        } catch (IOException e) {
            System.err.println("✗ Failed to save library: " + e.getMessage());
            throw e; // Re-throw to allow caller to handle
        }
    }

    /**
     * Loads a Library object from a binary file using Java deserialization.
     * Provides robust error handling for various failure scenarios.
     *
     * @param filename The filename of the binary data file to load
     * @return The deserialized Library object, or a new empty Library if loading fails
     */
    public Library loadLibrary(String filename) {
        // Input validation
        if (filename == null || filename.trim().isEmpty()) {
            System.err.println("✗ Invalid filename provided, creating new empty library");
            return new Library();
        }

        System.out.println("Loading library from binary file: " + filename);

        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {

            // Deserialize the library object
            Object loadedObject = objectIn.readObject();

            // Verify the loaded object is actually a Library
            if (loadedObject instanceof Library) {
                Library loadedLibrary = (Library) loadedObject;

                System.out.println("✓ Library loaded successfully");
                System.out.println("  File: " + filename);
                System.out.println("  Loaded state: " + loadedLibrary.toString());

                return loadedLibrary;
            } else {
                System.err.println("✗ File does not contain a valid Library object");
                System.err.println("  Creating new empty library");
                return new Library();
            }

        } catch (FileNotFoundException e) {
            // This is expected when the file doesn't exist yet
            System.out.println("◦ Library file not found (this is normal for first run)");
            System.out.println("  Creating new empty library");
            return new Library();

        } catch (ClassNotFoundException e) {
            System.err.println("✗ Library class not found during deserialization: " + e.getMessage());
            System.err.println("  This may indicate a version compatibility issue");
            System.err.println("  Creating new empty library");
            return new Library();

        } catch (InvalidClassException e) {
            System.err.println("✗ Library class version mismatch: " + e.getMessage());
            System.err.println("  The saved library was created with a different version");
            System.err.println("  Creating new empty library");
            return new Library();

        } catch (IOException e) {
            System.err.println("✗ I/O error while loading library: " + e.getMessage());
            System.err.println("  File may be corrupted or inaccessible");
            System.err.println("  Creating new empty library");
            return new Library();

        } catch (Exception e) {
            System.err.println("✗ Unexpected error while loading library: " + e.getMessage());
            System.err.println("  Creating new empty library");
            e.printStackTrace(); // Print stack trace for debugging
            return new Library();
        }
    }

    /**
     * Checks if a library data file exists and is readable.
     *
     * @param filename The filename to check
     * @return true if the file exists and is readable, false otherwise
     */
    public boolean libraryFileExists(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return false;
        }

        File file = new File(filename);
        return file.exists() && file.isFile() && file.canRead();
    }

    /**
     * Gets information about a library data file.
     *
     * @param filename The filename to analyze
     * @return A string with file information, or error message if file doesn't exist
     */
    public String getLibraryFileInfo(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return "Invalid filename provided";
        }

        File file = new File(filename);
        if (!file.exists()) {
            return "File does not exist: " + filename;
        }

        return String.format("File: %s, Size: %d bytes, Last modified: %s",
                           filename, file.length(), new java.util.Date(file.lastModified()));
    }
}