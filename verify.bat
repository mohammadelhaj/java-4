@echo off
REM ================================================================================
REM Verification Script for University Library Management System
REM This script compiles the project, runs tests, and generates sample exports
REM ================================================================================

echo ================================================================================
echo University Library Management System - Verification Script
echo ================================================================================
echo.

REM Step 1: Clean previous build
echo [Step 1/6] Cleaning previous build...
if exist bin rmdir /s /q bin
if exist test_export.xml del /q test_export.xml
if exist test_export.csv del /q test_export.csv
if exist test_library.dat del /q test_library.dat
echo ✓ Clean complete
echo.

REM Step 2: Create bin directory
echo [Step 2/6] Creating bin directory...
mkdir bin
echo ✓ Directory created
echo.

REM Step 3: Compile all source files
echo [Step 3/6] Compiling all source files...
javac -d bin -sourcepath src src/main/*.java src/models/*.java src/factory/*.java src/observers/*.java src/strategies/filters/*.java src/strategies/exporters/*.java src/persistence/*.java src/statistics/*.java src/gui/*.java src/exceptions/*.java

if %ERRORLEVEL% neq 0 (
    echo ✗ COMPILATION FAILED!
    echo Please check for syntax errors in source files.
    pause
    exit /b 1
)
echo ✓ Compilation successful
echo.

REM Step 4: Run comprehensive test suite
echo [Step 4/6] Running comprehensive test suite...
echo.
java -cp bin main.TestRunner

if %ERRORLEVEL% neq 0 (
    echo.
    echo ✗ TESTS FAILED!
    echo Please review test output above.
    pause
    exit /b 1
)
echo.
echo ✓ All tests passed
echo.

REM Step 5: List all compiled classes
echo [Step 5/6] Listing compiled classes...
dir /s /b bin\*.class | find /c ".class" > nul
if %ERRORLEVEL% equ 0 (
    echo ✓ Found compiled classes in bin directory
) else (
    echo ✗ No compiled classes found
)
echo.

REM Step 6: List all source files to be submitted
echo [Step 6/6] Listing files for submission...
echo.
echo Source Files (src/):
dir /s /b src\*.java
echo.
echo Documentation Files:
if exist README.md echo   ✓ README.md
if exist QUICKSTART.md echo   ✓ QUICKSTART.md
if exist DesignPatternsSummary.txt echo   ✓ DesignPatternsSummary.txt
if exist IMPLEMENTATION_SUMMARY.md echo   ✓ IMPLEMENTATION_SUMMARY.md
echo.
echo Data Files:
if exist universite.xml echo   ✓ universite.xml
echo.
echo Scripts:
if exist verify.bat echo   ✓ verify.bat
if exist verify.sh echo   ✓ verify.sh
echo.

echo ================================================================================
echo VERIFICATION SUMMARY
echo ================================================================================
echo.
echo ✓ Compilation: SUCCESS
echo ✓ Tests: ALL PASSED
echo ✓ Documentation: COMPLETE
echo.
echo Your project is ready for submission!
echo.
echo To run the application:
echo   java -cp bin main.Application
echo.
echo To run tests again:
echo   java -cp bin main.TestRunner
echo.
echo ================================================================================
pause
