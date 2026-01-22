# Quick Start Guide

Get the University Library System running in 3 simple steps!

## Step 1: Compile Everything

```bash
cd "C:\Users\USER\Desktop\java 4"
javac -d build -sourcepath src src/main/*.java src/models/*.java src/factory/*.java src/observers/*.java src/strategies/filters/*.java src/strategies/exporters/*.java src/persistence/*.java src/statistics/*.java src/gui/*.java src/exceptions/*.java
```

Or compile individually:
```bash
# Just the test runner
javac -d build -sourcepath src src/main/TestRunner.java

# Just the application
javac -d build -sourcepath src src/main/Application.java
```

## Step 2: Run Tests (Recommended First)

```bash
java -cp build main.TestRunner
```

Expected output:
```
===========================================
Library Management System - Test Suite
===========================================

TEST 1: Factory Pattern - Media Creation
✓ TEST PASSED: Factory Pattern

TEST 2: Observer Pattern - Notifications
✓ TEST PASSED: Observer Pattern

TEST 3: Strategy Pattern - Filters
✓ TEST PASSED: Filter Strategies

TEST 4: Strategy Pattern - Export
✓ TEST PASSED: Export Strategies

TEST 5: Serialization - Persistence
✓ TEST PASSED: Serialization

TEST 6: Statistics - Calculations
✓ TEST PASSED: Statistics

===========================================
Total Tests:  6
Passed:       6 (100.0%)
Failed:       0 (0.0%)
✓ ALL TESTS PASSED!
===========================================
```

## Step 3: Run the Application

```bash
java -cp build main.Application
```

The GUI will launch. Try these logins:

**Admin Access:**
- Username: `admin`
- Password: `admin`

**Student Access (examples from universite.xml):**
- Username: `alice.martin@issae.edu.lb`
- Password: `alice123`

OR

- Username: `eva.moreau@issae.edu.lb`
- Password: `eva654`

## What You Can Do

### As Admin:
1. Add new media (Documents, Videos, Quizzes)
2. View statistics sorted by access count
3. Export library to XML or CSV
4. See all media in the system

### As Student:
1. View notifications for new media
2. Filter media by:
   - Title (search keywords)
   - Author/Creator
   - Subject (e.g., NFP121, ELE201)
   - Specialty (Informatique, Electronique)
3. View media details (access count increments)

## Testing Individual Features

### Test Observer Pattern
```bash
# Run the application, login as admin, add a media item with subject "NFP121"
# Then login as alice.martin@issae.edu.lb - you'll see the notification!
```

### Test Filters
```bash
# Login as any student
# Use the filter dropdown to test:
# - "Title" filter with "Java"
# - "Author" filter with "Smith"
# - "Subject" filter with "NFP121"
# - "Specialty" filter with "Informatique"
```

### Test Statistics
```bash
# Login as admin
# Click "View Statistics"
# See media sorted by access count (most popular first)
```

### Test Export
```bash
# Login as admin
# Click "Export Library"
# Choose XML or CSV
# Check the exported file
```

### Test Persistence
```bash
# Run application, add some media
# Close application normally (File > Exit or close window)
# Run application again
# All your data is still there!
```

## Populate with Sample Data

To test with pre-populated data, modify Application.java:

```java
// After line where library is created, add:
SampleDataGenerator.populateLibraryWithSampleData(library);
```

Then recompile and run:
```bash
javac -d build -sourcepath src src/main/Application.java
java -cp build main.Application
```

You'll have 15 diverse media items to work with!

## Troubleshooting

**Problem:** "Error: Could not find or load main class main.Application"
**Solution:** Make sure you compiled first and are using `-cp build`

**Problem:** "universite.xml not found"
**Solution:** Make sure you're running from the project root directory where universite.xml exists

**Problem:** Tests fail
**Solution:** Delete any existing test_*.xml, test_*.csv, test_*.dat files and run again

**Problem:** GUI doesn't show
**Solution:** Make sure you have Java with GUI support (not headless JRE)

## Next Steps

1. Read the full README.md for detailed documentation
2. Try all the user workflows
3. Examine the test results to understand each pattern
4. Modify the code to add new features!

## File Checklist

Before running, ensure these files exist:
- ✓ `universite.xml` - Student data
- ✓ `src/main/Application.java` - Main application
- ✓ `src/main/TestRunner.java` - Test suite
- ✓ `build/` directory - Will be created during compilation
- ✓ `library.dat` - Will be created on first run

## Compilation Verification

After compilation, check that build/ contains:
```
build/
├── main/
│   ├── Application.class
│   ├── TestRunner.class
│   └── SampleDataGenerator.class
├── models/
│   ├── Library.class
│   ├── Student.class
│   ├── Media.class
│   └── ... (all model classes)
├── factory/
│   └── ... (all factory classes)
└── ... (all other packages)
```

## Success Indicators

✓ All tests pass (100%)
✓ Application GUI launches
✓ Can login as admin and student
✓ Can add media and see notifications
✓ Can filter and search media
✓ Can export to XML/CSV
✓ Statistics show correct sorting
✓ Data persists after restart

Happy testing! 🎉
