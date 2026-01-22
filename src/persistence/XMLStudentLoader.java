package persistence;

import models.Student;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 * XMLStudentLoader class provides functionality to load student data
 * from XML files using Java's built-in DOM parser.
 *
 * This class parses XML files with the following structure:
 * <issae>
 *   <specialite nom="Informatique">
 *     <etudiant username="user@issae.edu.lb" password="12345">
 *       <valeur>NFP121</valeur>
 *       <valeur>NFA035</valeur>
 *     </etudiant>
 *   </specialite>
 * </issae>
 *
 * Features:
 * - Robust XML parsing with comprehensive error handling
 * - Support for multiple specialties and students
 * - Automatic subject code extraction and assignment
 * - Detailed logging and error reporting
 * - Graceful handling of malformed XML
 *
 * Benefits of XML-based student data:
 * - Human-readable and editable format
 * - Standard format for data exchange
 * - Easy to generate from external systems
 * - Supports hierarchical data structure naturally
 */
public class XMLStudentLoader {

    /**
     * Loads student data from an XML file using DOM parser.
     *
     * @param xmlFilePath The path to the XML file containing student data
     * @return List of Student objects loaded from the XML, empty list if loading fails
     */
    public List<Student> loadStudents(String xmlFilePath) {
        List<Student> students = new ArrayList<Student>();

        // Input validation
        if (xmlFilePath == null || xmlFilePath.trim().isEmpty()) {
            System.err.println("✗ XML file path cannot be null or empty");
            return students;
        }

        System.out.println("Loading students from XML file: " + xmlFilePath);

        try {
            // Check if file exists
            File xmlFile = new File(xmlFilePath);
            if (!xmlFile.exists()) {
                System.err.println("✗ XML file not found: " + xmlFilePath);
                return students;
            }

            // Create DOM parser
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Parse the XML file
            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            System.out.println("✓ XML file parsed successfully");

            // Verify root element
            Element rootElement = document.getDocumentElement();
            if (!"issae".equals(rootElement.getNodeName())) {
                System.err.println("✗ Invalid XML structure: root element should be 'issae'");
                return students;
            }

            // Process all specialties
            NodeList specialtyNodes = rootElement.getElementsByTagName("specialite");
            System.out.println("Found " + specialtyNodes.getLength() + " specialties");

            for (int i = 0; i < specialtyNodes.getLength(); i++) {
                Node specialtyNode = specialtyNodes.item(i);

                if (specialtyNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element specialtyElement = (Element) specialtyNode;
                    String specialtyName = specialtyElement.getAttribute("nom");

                    if (specialtyName == null || specialtyName.trim().isEmpty()) {
                        System.err.println("✗ Specialty missing 'nom' attribute, skipping");
                        continue;
                    }

                    System.out.println("Processing specialty: " + specialtyName);

                    // Process students in this specialty
                    NodeList studentNodes = specialtyElement.getElementsByTagName("etudiant");
                    System.out.println("  Found " + studentNodes.getLength() + " students");

                    for (int j = 0; j < studentNodes.getLength(); j++) {
                        Student student = parseStudent(studentNodes.item(j), specialtyName);
                        if (student != null) {
                            students.add(student);
                            System.out.println("  ✓ Loaded student: " + student.getUsername() +
                                             " (" + student.getSubjectCodes().size() + " subjects)");
                        }
                    }
                }
            }

            System.out.println("✓ Successfully loaded " + students.size() + " students total");

        } catch (ParserConfigurationException e) {
            System.err.println("✗ XML parser configuration error: " + e.getMessage());
        } catch (SAXException e) {
            System.err.println("✗ XML parsing error (malformed XML): " + e.getMessage());
        } catch (IOException e) {
            System.err.println("✗ I/O error while reading XML file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("✗ Unexpected error while loading students: " + e.getMessage());
            e.printStackTrace();
        }

        return students;
    }

    /**
     * Parses a single student element from the XML.
     *
     * @param studentNode The XML node representing a student
     * @param specialtyName The specialty this student belongs to
     * @return A Student object, or null if parsing fails
     */
    private Student parseStudent(Node studentNode, String specialtyName) {
        try {
            if (studentNode.getNodeType() != Node.ELEMENT_NODE) {
                return null;
            }

            Element studentElement = (Element) studentNode;

            // Extract student attributes
            String username = studentElement.getAttribute("username");
            String password = studentElement.getAttribute("password");

            if (username == null || username.trim().isEmpty()) {
                System.err.println("    ✗ Student missing username attribute, skipping");
                return null;
            }

            if (password == null || password.trim().isEmpty()) {
                System.err.println("    ✗ Student missing password attribute, skipping");
                return null;
            }

            // Create student object
            Student student = new Student(username.trim(), password.trim(), specialtyName);

            // Extract subject codes
            NodeList subjectNodes = studentElement.getElementsByTagName("valeur");
            for (int k = 0; k < subjectNodes.getLength(); k++) {
                Node subjectNode = subjectNodes.item(k);
                if (subjectNode.getNodeType() == Node.ELEMENT_NODE) {
                    String subjectCode = subjectNode.getTextContent();
                    if (subjectCode != null && !subjectCode.trim().isEmpty()) {
                        student.addSubjectCode(subjectCode.trim());
                    }
                }
            }

            return student;

        } catch (Exception e) {
            System.err.println("    ✗ Error parsing student: " + e.getMessage());
            return null;
        }
    }

    /**
     * Validates the structure of an XML student file without fully parsing it.
     *
     * @param xmlFilePath The path to the XML file to validate
     * @return true if the file has a valid basic structure, false otherwise
     */
    public boolean validateXMLStructure(String xmlFilePath) {
        try {
            File xmlFile = new File(xmlFilePath);
            if (!xmlFile.exists()) {
                return false;
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            Element rootElement = document.getDocumentElement();
            if (!"issae".equals(rootElement.getNodeName())) {
                return false;
            }

            NodeList specialtyNodes = rootElement.getElementsByTagName("specialite");
            return specialtyNodes.getLength() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets information about an XML student file.
     *
     * @param xmlFilePath The path to the XML file to analyze
     * @return A string with file information and structure summary
     */
    public String getXMLFileInfo(String xmlFilePath) {
        try {
            File xmlFile = new File(xmlFilePath);
            if (!xmlFile.exists()) {
                return "XML file does not exist: " + xmlFilePath;
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            Element rootElement = document.getDocumentElement();
            NodeList specialtyNodes = rootElement.getElementsByTagName("specialite");
            NodeList studentNodes = rootElement.getElementsByTagName("etudiant");

            return String.format("XML File: %s, Size: %d bytes, Specialties: %d, Students: %d",
                               xmlFilePath, xmlFile.length(),
                               specialtyNodes.getLength(), studentNodes.getLength());

        } catch (Exception e) {
            return "Error analyzing XML file: " + e.getMessage();
        }
    }
}