University Multimedia Library Management System - GUI Application
=======================================================================

USAGE:
1. Run the application: java -cp build main.Main
2. A login window will appear

LOGIN CREDENTIALS:
==================

STUDENTS (from universite.xml):
- alice.martin@issae.edu.lb / alice123
- bob.dupont@issae.edu.lb / bob456
- claire.bernard@issae.edu.lb / claire789
- david.rousseau@issae.edu.lb / david012
- eva.moreau@issae.edu.lb / eva345
- frank.petit@issae.edu.lb / frank678
- grace.lambert@issae.edu.lb / grace901
- henri.durand@issae.edu.lb / henri234

ADMINISTRATOR:
- admin / admin

FEATURES:
=========

LoginFrame:
- Username/password authentication
- Student access to StudentFrame
- Administrator access to AdminFrame

StudentFrame:
- Search media by Title, Author, Subject, or Specialty
- View search results in list format
- Display detailed media information
- View media (increments access count)
- Real-time notifications panel
- Subject-aware filtering

AdminFrame:
TAB 1 - Add Media:
- Create new media (Document/Video/Quiz) with type-specific fields
- Assign to multiple subjects via checkboxes
- Uses MediaFactoryManager and triggers Observer notifications

TAB 2 - View/Manage Media:
- Table view of all media with ID, Title, Author, Type, Access Count
- Delete selected media functionality
- Refresh table data

TAB 3 - Export Data:
- Export all media to XML or CSV format
- File chooser for destination selection
- Uses ExportContext with strategy pattern

TAB 4 - Statistics:
- Generate reports by Subject, Specialty, or Overall library usage
- Formatted reports with professional layout
- Save reports to text files

MENU BAR:
- Save Library: Persist library data to binary file
- Load Library: Restore library data from file
- Exit: Close application

SAMPLE MEDIA:
=============
The application includes 5 sample media items with subject codes:
- Java Programming Guide (NFP121)
- Object-Oriented Programming Lecture (NFP121)
- Database Design Principles (NFP107)
- SQL Fundamentals Quiz (NFP107)
- Software Engineering Practices (NFP121, NFP115)

TESTING:
========

STUDENT TESTING:
1. Login as a student (use credentials above)
2. Try different search filters:
   - By Title: search for "Java" or "Database"
   - By Author: search for "Dr. Smith" or "Tech Publications"
   - By Subject: search for "NFP121" or "NFP107"
   - By Specialty: search for "Informatique" or "Computer Science"
3. Select a media item to view details
4. Click "View Media" to increment access count
5. Check notifications panel for updates

ADMIN TESTING:
1. Login with admin/admin credentials
2. ADD MEDIA TAB:
   - Create new Document with pages field
   - Create new Video with duration field
   - Create new Quiz with duration and difficulty fields
   - Select subject checkboxes (NFP121, NFP107, etc.)
   - Verify media is added and students get notifications
3. VIEW/MANAGE MEDIA TAB:
   - View all media in table format
   - Select and delete media items
   - Use refresh button to update table
4. EXPORT DATA TAB:
   - Export to XML or CSV format
   - Choose save location with file chooser
5. STATISTICS TAB:
   - Generate "Overall" report to see library statistics
   - Generate "By Subject" report (select NFP121 or NFP107)
   - Generate "By Specialty" report (enter "Informatique" or "Electronique")
   - Save generated reports to file
6. MENU OPTIONS:
   - Use "Save Library" to persist current state
   - Use "Load Library" to restore previous state

The system integrates all the design patterns and features:
- Factory Pattern for media creation
- Observer Pattern for notifications
- Strategy Pattern for filtering
- Subject-media linking
- Statistics tracking
- Persistence support