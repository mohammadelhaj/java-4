#!/bin/bash
################################################################################
# Verification Script for University Library Management System
# This script compiles the project, runs tests, and generates sample exports
################################################################################

echo "================================================================================"
echo "University Library Management System - Verification Script"
echo "================================================================================"
echo ""

# Step 1: Clean previous build
echo "[Step 1/6] Cleaning previous build..."
rm -rf bin
rm -f test_export.xml test_export.csv test_library.dat
echo "✓ Clean complete"
echo ""

# Step 2: Create bin directory
echo "[Step 2/6] Creating bin directory..."
mkdir -p bin
echo "✓ Directory created"
echo ""

# Step 3: Compile all source files
echo "[Step 3/6] Compiling all source files..."
javac -d bin -sourcepath src \
    src/main/*.java \
    src/models/*.java \
    src/factory/*.java \
    src/observers/*.java \
    src/strategies/filters/*.java \
    src/strategies/exporters/*.java \
    src/persistence/*.java \
    src/statistics/*.java \
    src/gui/*.java \
    src/exceptions/*.java

if [ $? -ne 0 ]; then
    echo "✗ COMPILATION FAILED!"
    echo "Please check for syntax errors in source files."
    exit 1
fi
echo "✓ Compilation successful"
echo ""

# Step 4: Run comprehensive test suite
echo "[Step 4/6] Running comprehensive test suite..."
echo ""
java -cp bin main.TestRunner

if [ $? -ne 0 ]; then
    echo ""
    echo "✗ TESTS FAILED!"
    echo "Please review test output above."
    exit 1
fi
echo ""
echo "✓ All tests passed"
echo ""

# Step 5: List all compiled classes
echo "[Step 5/6] Listing compiled classes..."
class_count=$(find bin -name "*.class" | wc -l)
echo "✓ Found $class_count compiled classes in bin directory"
echo ""

# Step 6: List all source files to be submitted
echo "[Step 6/6] Listing files for submission..."
echo ""
echo "Source Files (src/):"
find src -name "*.java" -type f
echo ""

echo "Documentation Files:"
[ -f README.md ] && echo "  ✓ README.md"
[ -f QUICKSTART.md ] && echo "  ✓ QUICKSTART.md"
[ -f DesignPatternsSummary.txt ] && echo "  ✓ DesignPatternsSummary.txt"
[ -f IMPLEMENTATION_SUMMARY.md ] && echo "  ✓ IMPLEMENTATION_SUMMARY.md"
echo ""

echo "Data Files:"
[ -f universite.xml ] && echo "  ✓ universite.xml"
echo ""

echo "Scripts:"
[ -f verify.bat ] && echo "  ✓ verify.bat"
[ -f verify.sh ] && echo "  ✓ verify.sh"
echo ""

echo "================================================================================"
echo "VERIFICATION SUMMARY"
echo "================================================================================"
echo ""
echo "✓ Compilation: SUCCESS"
echo "✓ Tests: ALL PASSED"
echo "✓ Documentation: COMPLETE"
echo ""
echo "Your project is ready for submission!"
echo ""
echo "To run the application:"
echo "  java -cp bin main.Application"
echo ""
echo "To run tests again:"
echo "  java -cp bin main.TestRunner"
echo ""
echo "================================================================================"
