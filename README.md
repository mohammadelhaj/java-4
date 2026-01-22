# University Multimedia Library Management System

A comprehensive Java-based library management system demonstrating multiple design patterns for managing multimedia educational resources at ISSAE University.

## Project Description

This system provides complete functionality for:
- Managing students, specialties, and multimedia resources (Documents, Videos, Quizzes)
- Automatic notifications when new media is added (Observer Pattern)
- Flexible media creation using factories (Factory Pattern)
- Multiple filtering and export strategies (Strategy Pattern)
- Hierarchical organization of library resources (Composite Pattern)
- Persistent data storage with auto-save (Serialization)

## How to Compile

```bash
# Navigate to project directory
cd "C:\Users\USER\Desktop\java 4"

# Compile all source files
javac -d bin src/**/*.java

# Alternative: Compile with explicit package structure
javac -d bin -sourcepath src src/main/*.java src/models/*.java src/factory/*.java src/observers/*.java src/strategies/filters/*.java src/strategies/exporters/*.java src/persistence/*.java src/statistics/*.java src/gui/*.java src/exceptions/*.java
```

**Note:** The `bin` directory will be created automatically if it doesn't exist.

## How to Run

### Run Main Application (GUI)

```bash
java -cp bin main.Application
```

This will:
1. Load students from `universite.xml`
2. Load existing library data from `library.dat` (or create new)
3. Register students as observers for media notifications
4. Populate academic specialties from student enrollment
5. Setup auto-save on application exit
6. Display login window

### Run Test Suite

```bash
java -cp bin main.TestRunner
```

This runs comprehensive tests for all design patterns and features.

## Default Credentials

### Administrator Access
- **Username:** `admin`
- **Password:** `admin`

Administrator can:
- Add new media (Documents, Videos, Quizzes)
- View usage statistics
- Export library data to XML/CSV
- View all media in the system

### Student Access

Use any student credentials from `universite.xml`:

**Computer Science (Informatique) Students:**
- Username: `alice.martin@issae.edu.lb` / Password: `alice123`
- Username: `bob.dupont@issae.edu.lb` / Password: `bob456`
- Username: `claire.bernard@issae.edu.lb` / Password: `claire789`
- Username: `david.rousseau@issae.edu.lb` / Password: `david321`

**Electronics (Electronique) Students:**
- Username: `eva.moreau@issae.edu.lb` / Password: `eva654`
- Username: `frank.petit@issae.edu.lb` / Password: `frank987`
- Username: `grace.lambert@issae.edu.lb` / Password: `grace147`
- Username: `henri.durand@issae.edu.lb` / Password: `henri258`

Students can:
- Receive notifications for new media in their subjects
- Filter media by Title, Author, Subject, or Specialty
- View media details (access count tracks usage)
- See personalized media recommendations

## File Structure

```
java 4/
│
├── src/                          # Source code directory
│   ├── main/                     # Main application classes
│   │   ├── Application.java      # Main entry point with auto-save
│   │   ├── Main.java             # Alternative entry point
│   │   ├── SampleDataGenerator.java  # Test data generation
│   │   └── TestRunner.java       # Comprehensive test suite
│   │
│   ├── models/                   # Domain model classes
│   │   ├── Library.java          # Main library container (Subject for Observer)
│   │   ├── Student.java          # Student model (Observer implementation)
│   │   ├── Media.java            # Abstract base class for all media
│   │   ├── Document.java         # Concrete media: books, papers, PDFs
│   │   ├── VideoSession.java     # Concrete media: video lectures
│   │   ├── OnlineQuiz.java       # Concrete media: interactive quizzes
│   │   ├── Specialty.java        # Academic specialty/major
│   │   └── Subject.java          # Course subject
│   │
│   ├── factory/                  # Factory Pattern implementation
│   │   ├── MediaFactory.java     # Factory interface
│   │   ├── DocumentFactory.java  # Creates Document objects
│   │   ├── VideoFactory.java     # Creates VideoSession objects
│   │   ├── QuizFactory.java      # Creates OnlineQuiz objects
│   │   └── MediaFactoryManager.java  # Factory registry/manager
│   │
│   ├── observers/                # Observer Pattern interfaces
│   │   ├── Observer.java         # Observer interface (implemented by Student)
│   │   └── Subject.java          # Subject interface (implemented by Library)
│   │
│   ├── strategies/               # Strategy Pattern implementations
│   │   ├── filters/              # Filter strategies
│   │   │   ├── MediaFilter.java  # Strategy interface for filtering
│   │   │   ├── FilterByTitle.java      # Filter by keyword in title
│   │   │   ├── FilterByAuthor.java     # Filter by author/creator
│   │   │   ├── FilterBySubject.java    # Filter by subject code
│   │   │   ├── FilterBySpecialty.java  # Filter by specialty
│   │   │   └── FilterContext.java      # Context for filter strategies
│   │   │
│   │   └── exporters/            # Export strategies
│   │       ├── DataExporter.java # Strategy interface for exporting
│   │       ├── XMLExporter.java  # Export to XML format
│   │       ├── CSVExporter.java  # Export to CSV format
│   │       └── ExportContext.java  # Context for export strategies
│   │
│   ├── persistence/              # Data persistence layer
│   │   ├── DataSerializer.java   # Binary serialization handler
│   │   └── XMLStudentLoader.java # XML parser for student data
│   │
│   ├── statistics/               # Statistics and reporting
│   │   ├── MediaStats.java       # Media statistics data object
│   │   ├── StatisticsGenerator.java  # Generates usage statistics
│   │   └── ReportFormatter.java  # Formats statistics reports
│   │
│   ├── gui/                      # Graphical user interface
│   │   ├── LoginFrame.java       # Login/authentication screen
│   │   ├── AdminFrame.java       # Administrator dashboard
│   │   └── StudentFrame.java     # Student dashboard
│   │
│   └── exceptions/               # Custom exception classes
│       ├── MediaNotFoundException.java
│       ├── InvalidMediaDataException.java
│       ├── DataPersistenceException.java
│       └── AuthenticationException.java
│
├── bin/                          # Compiled .class files (created by javac)
│
├── universite.xml                # Student data (loaded at startup)
├── library.dat                   # Serialized library data (auto-saved)
│
├── README.md                     # This file
├── QUICKSTART.md                 # Quick start guide
├── DesignPatternsSummary.txt     # Detailed design patterns documentation
├── IMPLEMENTATION_SUMMARY.md     # Complete implementation details
│
└── verify.bat / verify.sh        # Verification script for submission

```

## Design Patterns Used

### 1. Factory Pattern (Creational)
**Classes:** `MediaFactory`, `DocumentFactory`, `VideoFactory`, `QuizFactory`, `MediaFactoryManager`

**Purpose:** Encapsulates media object creation, allowing flexible addition of new media types without modifying existing code.

**Benefits:**
- Centralized object creation logic
- Easy to add new media types (just create new factory)
- Consistent validation and ID generation
- Type-safe media creation

### 2. Observer Pattern (Behavioral)
**Classes:** `Subject` (interface), `Observer` (interface), `Library` (Subject), `Student` (Observer)

**Purpose:** Automatically notifies students when new media relevant to their subjects is added to the library.

**Benefits:**
- Loose coupling between Library and Students
- Dynamic subscription/unsubscription
- Automatic notifications without polling
- Scalable to multiple observer types

### 3. Strategy Pattern (Behavioral)
**Classes:**
- Filters: `MediaFilter`, `FilterByTitle`, `FilterByAuthor`, `FilterBySubject`, `FilterBySpecialty`, `FilterContext`
- Exporters: `DataExporter`, `XMLExporter`, `CSVExporter`, `ExportContext`

**Purpose:** Enables runtime switching between different filtering algorithms and export formats.

**Benefits:**
- Swap algorithms at runtime
- Easy to add new strategies
- Eliminates large if-else chains
- Each strategy independently testable

### 4. Composite Pattern (Structural)
**Classes:** `Library`, `Specialty`, `Subject`, `Media`

**Purpose:** Organizes library resources in a hierarchical tree structure: Library → Specialty → Subject → Media

**Benefits:**
- Natural hierarchical organization
- Uniform treatment of individual objects and compositions
- Easy navigation of hierarchy
- Scalable structure

### 5. Serialization Pattern (Persistence)
**Classes:** `DataSerializer`, all Serializable models

**Purpose:** Persists complete library state to disk with automatic save on application exit.

**Benefits:**
- Complete state preservation
- Relationship preservation (students, media, observers)
- Auto-save prevents data loss
- Simple API (saveLibrary/loadLibrary)

For detailed information about each pattern including implementation details, extension guidelines, and code examples, see `DesignPatternsSummary.txt`.

## Key Features

### For Administrators
- **Add Media:** Create new Documents, VideoSessions, or OnlineQuizzes
- **View Statistics:** See most accessed media sorted by usage
- **Export Data:** Export library to XML or CSV formats
- **Manage Library:** Full control over media collection

### For Students
- **Notifications:** Automatic alerts for new media in enrolled subjects
- **Filter Media:** Search by Title, Author, Subject, or Specialty
- **Track Usage:** Media access counts track popularity
- **Personalized View:** See only relevant media for your specialty

### System Features
- **Auto-Save:** Library data automatically saved on exit
- **Persistence:** All data preserved between sessions
- **Observer Notifications:** Real-time updates when media is added
- **Flexible Architecture:** Easy to extend with new patterns

## Quick Test Workflow

1. **Compile the project:**
   ```bash
   javac -d bin src/**/*.java
   ```

2. **Run the test suite:**
   ```bash
   java -cp bin main.TestRunner
   ```
   Expected: All 6 tests pass (Factory, Observer, Filters, Export, Serialization, Statistics)

3. **Run the application:**
   ```bash
   java -cp bin main.Application
   ```

4. **Test Observer Pattern:**
   - Login as admin (admin/admin)
   - Add a Document with subject "NFP121"
   - Logout and login as alice.martin@issae.edu.lb
   - See notification for new media

5. **Test Filter Strategies:**
   - Login as any student
   - Try each filter type with different criteria
   - Verify correct results

6. **Test Export:**
   - Login as admin
   - Export to XML and CSV
   - Verify files are created

7. **Test Persistence:**
   - Add some media, close application
   - Run application again
   - Verify data is preserved

## Documentation Files

- **README.md** (this file) - Overview and getting started
- **QUICKSTART.md** - Minimal steps to get running
- **DesignPatternsSummary.txt** - Comprehensive pattern documentation
- **IMPLEMENTATION_SUMMARY.md** - Complete implementation details

## Requirements

- Java JDK 8 or higher
- Operating System: Windows, Linux, or macOS
- GUI Support: Requires non-headless JRE for Swing GUI

## Troubleshooting

**Problem:** `universite.xml not found`
**Solution:** Ensure you're running from the project root directory where `universite.xml` exists

**Problem:** `NoClassDefFoundError`
**Solution:** Recompile all files: `javac -d bin src/**/*.java`

**Problem:** GUI doesn't appear
**Solution:** Ensure you have JRE with GUI support (not headless version)

**Problem:** Data not persisting
**Solution:** Ensure proper application shutdown (don't kill process) and check write permissions

## Project Statistics

- **Total Classes:** 35+
- **Design Patterns:** 5 major patterns
- **Test Coverage:** 6 comprehensive tests
- **Code Quality:** Fully documented with Javadoc
- **Lines of Code:** ~4,000+

## Authors

ISSAE University - Software Engineering Project

## License

Educational Project - ISSAE University 2024
