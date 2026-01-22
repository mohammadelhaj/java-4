package gui;

import models.*;
import factory.MediaFactoryManager;
import strategies.exporters.*;
import statistics.*;
import persistence.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AdminFrame provides the administrative interface for managing the library.
 * Features include adding media, managing existing media, exporting data, and generating statistics.
 */
public class AdminFrame extends JFrame {
    private Library library;
    private MediaFactoryManager factoryManager;
    private StatisticsGenerator statsGenerator;
    private ReportFormatter reportFormatter;

    // Define fonts for consistent sizing
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 20);
    private static final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 16);
    private static final Font FIELD_FONT = new Font("Arial", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font TABLE_FONT = new Font("Arial", Font.PLAIN, 14);
    private static final Font TABLE_HEADER_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font TAB_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font MENU_FONT = new Font("Arial", Font.PLAIN, 14);
    private static final Font REPORT_FONT = new Font("Monospaced", Font.PLAIN, 14);

    // Add Media tab components
    private JComboBox<String> mediaTypeCombo;
    private JTextField titleField, authorField, yearField, descriptionField;
    private JPanel typeSpecificPanel;
    private JTextField numberOfPagesField, durationMinutesField, estimatedDurationField, difficultyLevelField;
    private java.util.List<JCheckBox> subjectCheckBoxes;
    private JPanel subjectPanel;

    // View/Manage Media tab components
    private DefaultTableModel mediaTableModel;
    private JTable mediaTable;

    // Export tab components
    private JComboBox<String> exportFormatCombo;

    // Statistics tab components
    private JComboBox<String> reportTypeCombo;
    private JComboBox<String> subjectCombo;
    private JTextField specialtyField;
    private JTextArea reportArea;

    public AdminFrame(Library library) {
        this.library = library;
        this.factoryManager = new MediaFactoryManager();
        this.statsGenerator = new StatisticsGenerator(library);
        this.reportFormatter = new ReportFormatter();

        initializeGUI();
        refreshSubjectCheckboxes();
        refreshMediaTable();
    }

    private void initializeGUI() {
        setTitle("University Library - Administration");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 700));
        setSize(1200, 800);
        setLocationRelativeTo(null);

        // Create menu bar
        createMenuBar();

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(TAB_FONT);

        // Add tabs
        tabbedPane.addTab("Add Media", createAddMediaTab());
        tabbedPane.addTab("View/Manage Media", createManageMediaTab());
        tabbedPane.addTab("Export Data", createExportTab());
        tabbedPane.addTab("Statistics", createStatisticsTab());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setFont(MENU_FONT);

        JMenuItem saveLibraryItem = new JMenuItem("Save Library");
        saveLibraryItem.setFont(MENU_FONT);
        saveLibraryItem.addActionListener(e -> saveLibrary());
        fileMenu.add(saveLibraryItem);

        JMenuItem loadLibraryItem = new JMenuItem("Load Library");
        loadLibraryItem.setFont(MENU_FONT);
        loadLibraryItem.addActionListener(e -> loadLibrary());
        fileMenu.add(loadLibraryItem);

        fileMenu.addSeparator();

        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.setFont(MENU_FONT);
        logoutItem.addActionListener(e -> logout());
        fileMenu.add(logoutItem);

        JMenuItem exitItem = new JMenuItem("Exit Application");
        exitItem.setFont(MENU_FONT);
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private JPanel createAddMediaTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Main form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        TitledBorder border = BorderFactory.createTitledBorder("Add New Media");
        border.setTitleFont(TITLE_FONT);
        formPanel.setBorder(border);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Media type
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel typeLabel = new JLabel("Media Type:");
        typeLabel.setFont(LABEL_FONT);
        formPanel.add(typeLabel, gbc);

        mediaTypeCombo = new JComboBox<>(new String[]{"Document", "Video", "Quiz"});
        mediaTypeCombo.setFont(FIELD_FONT);
        mediaTypeCombo.setPreferredSize(new Dimension(200, 35));
        mediaTypeCombo.addActionListener(e -> updateTypeSpecificPanel());
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(mediaTypeCombo, gbc);

        // Basic fields
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setFont(LABEL_FONT);
        formPanel.add(titleLabel, gbc);
        titleField = new JTextField(30);
        titleField.setFont(FIELD_FONT);
        titleField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(titleField, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(LABEL_FONT);
        formPanel.add(authorLabel, gbc);
        authorField = new JTextField(30);
        authorField.setFont(FIELD_FONT);
        authorField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(authorField, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel yearLabel = new JLabel("Year:");
        yearLabel.setFont(LABEL_FONT);
        formPanel.add(yearLabel, gbc);
        yearField = new JTextField(10);
        yearField.setFont(FIELD_FONT);
        yearField.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1;
        formPanel.add(yearField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(LABEL_FONT);
        formPanel.add(descLabel, gbc);
        descriptionField = new JTextField(30);
        descriptionField.setFont(FIELD_FONT);
        descriptionField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(descriptionField, gbc);

        // Type-specific panel
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 5;
        JLabel typeSpecLabel = new JLabel("Type-specific:");
        typeSpecLabel.setFont(LABEL_FONT);
        formPanel.add(typeSpecLabel, gbc);

        typeSpecificPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        typeSpecificPanel.setBorder(BorderFactory.createEtchedBorder());
        typeSpecificPanel.setPreferredSize(new Dimension(400, 50));
        gbc.gridx = 1; gbc.gridwidth = 2;
        formPanel.add(typeSpecificPanel, gbc);

        // Initialize type-specific fields
        numberOfPagesField = new JTextField(10);
        numberOfPagesField.setFont(FIELD_FONT);
        durationMinutesField = new JTextField(10);
        durationMinutesField.setFont(FIELD_FONT);
        estimatedDurationField = new JTextField(10);
        estimatedDurationField.setFont(FIELD_FONT);
        difficultyLevelField = new JTextField(15);
        difficultyLevelField.setFont(FIELD_FONT);

        // Subject selection
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 6;
        JLabel subjectLabel = new JLabel("Subjects:");
        subjectLabel.setFont(LABEL_FONT);
        formPanel.add(subjectLabel, gbc);

        subjectPanel = new JPanel();
        subjectPanel.setLayout(new BoxLayout(subjectPanel, BoxLayout.Y_AXIS));
        subjectPanel.setBorder(BorderFactory.createEtchedBorder());
        JScrollPane subjectScrollPane = new JScrollPane(subjectPanel);
        subjectScrollPane.setPreferredSize(new Dimension(400, 150));
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(subjectScrollPane, gbc);

        // Add button
        JButton addButton = new JButton("Add Media");
        addButton.setFont(BUTTON_FONT);
        addButton.setPreferredSize(new Dimension(150, 45));
        addButton.addActionListener(new AddMediaActionListener());
        gbc.gridx = 1; gbc.gridy = 7; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(addButton, gbc);

        panel.add(formPanel, BorderLayout.CENTER);

        // Update type-specific panel initially
        updateTypeSpecificPanel();

        return panel;
    }

    private JPanel createManageMediaTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titleLabel = new JLabel("Library Media");
        titleLabel.setFont(TITLE_FONT);
        titlePanel.add(titleLabel);
        panel.add(titlePanel, BorderLayout.NORTH);

        // Create table
        String[] columns = {"ID", "Title", "Author", "Type", "Access Count"};
        mediaTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        mediaTable = new JTable(mediaTableModel);
        mediaTable.setFont(TABLE_FONT);
        mediaTable.setRowHeight(30);
        mediaTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Set header font
        JTableHeader header = mediaTable.getTableHeader();
        header.setFont(TABLE_HEADER_FONT);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        // Set column widths
        mediaTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        mediaTable.getColumnModel().getColumn(1).setPreferredWidth(300);
        mediaTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        mediaTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        mediaTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane tableScrollPane = new JScrollPane(mediaTable);
        tableScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        panel.add(tableScrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setFont(BUTTON_FONT);
        deleteButton.setPreferredSize(new Dimension(150, 40));
        deleteButton.addActionListener(e -> deleteSelectedMedia());
        buttonPanel.add(deleteButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(BUTTON_FONT);
        refreshButton.setPreferredSize(new Dimension(120, 40));
        refreshButton.addActionListener(e -> refreshMediaTable());
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createExportTab() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.CENTER;

        // Title
        JLabel titleLabel = new JLabel("Export Library Data");
        titleLabel.setFont(TITLE_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Format selection
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel formatLabel = new JLabel("Export Format:");
        formatLabel.setFont(LABEL_FONT);
        panel.add(formatLabel, gbc);

        exportFormatCombo = new JComboBox<>(new String[]{"XML", "CSV"});
        exportFormatCombo.setFont(FIELD_FONT);
        exportFormatCombo.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(exportFormatCombo, gbc);

        // Export button
        JButton exportButton = new JButton("Export");
        exportButton.setFont(BUTTON_FONT);
        exportButton.setPreferredSize(new Dimension(150, 45));
        exportButton.addActionListener(new ExportActionListener());
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(exportButton, gbc);

        return panel;
    }

    private JPanel createStatisticsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Control panel
        JPanel controlPanel = new JPanel(new GridBagLayout());
        TitledBorder border = BorderFactory.createTitledBorder("Report Options");
        border.setTitleFont(TITLE_FONT);
        controlPanel.setBorder(border);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Report type
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel reportTypeLabel = new JLabel("Report Type:");
        reportTypeLabel.setFont(LABEL_FONT);
        controlPanel.add(reportTypeLabel, gbc);

        reportTypeCombo = new JComboBox<>(new String[]{"By Subject", "By Specialty", "Overall"});
        reportTypeCombo.setFont(FIELD_FONT);
        reportTypeCombo.setPreferredSize(new Dimension(200, 35));
        reportTypeCombo.addActionListener(e -> updateStatisticsControls());
        gbc.gridx = 1;
        controlPanel.add(reportTypeCombo, gbc);

        // Subject selection
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setFont(LABEL_FONT);
        controlPanel.add(subjectLabel, gbc);

        subjectCombo = new JComboBox<>();
        subjectCombo.setFont(FIELD_FONT);
        subjectCombo.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        controlPanel.add(subjectCombo, gbc);

        // Specialty field
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel specialtyLabel = new JLabel("Specialty:");
        specialtyLabel.setFont(LABEL_FONT);
        controlPanel.add(specialtyLabel, gbc);

        specialtyField = new JTextField(25);
        specialtyField.setFont(FIELD_FONT);
        specialtyField.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        controlPanel.add(specialtyField, gbc);

        // Generate button
        JButton generateButton = new JButton("Generate Report");
        generateButton.setFont(BUTTON_FONT);
        generateButton.setPreferredSize(new Dimension(180, 40));
        generateButton.addActionListener(new GenerateReportActionListener());
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        controlPanel.add(generateButton, gbc);

        panel.add(controlPanel, BorderLayout.NORTH);

        // Report area
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(REPORT_FONT);
        reportArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane reportScrollPane = new JScrollPane(reportArea);
        reportScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JPanel reportPanel = new JPanel(new BorderLayout());
        TitledBorder reportBorder = BorderFactory.createTitledBorder("Report Output");
        reportBorder.setTitleFont(TITLE_FONT);
        reportPanel.setBorder(reportBorder);
        reportPanel.add(reportScrollPane, BorderLayout.CENTER);

        panel.add(reportPanel, BorderLayout.CENTER);

        // Save button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton saveReportButton = new JButton("Save Report");
        saveReportButton.setFont(BUTTON_FONT);
        saveReportButton.setPreferredSize(new Dimension(150, 40));
        saveReportButton.addActionListener(e -> saveReport());
        buttonPanel.add(saveReportButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Initialize controls
        updateStatisticsControls();
        refreshSubjectCombo();

        return panel;
    }

    private void updateTypeSpecificPanel() {
        typeSpecificPanel.removeAll();
        String selectedType = (String) mediaTypeCombo.getSelectedItem();

        switch (selectedType) {
            case "Document":
                JLabel pagesLabel = new JLabel("Pages:");
                pagesLabel.setFont(LABEL_FONT);
                typeSpecificPanel.add(pagesLabel);
                numberOfPagesField.setPreferredSize(new Dimension(100, 30));
                typeSpecificPanel.add(numberOfPagesField);
                break;
            case "Video":
                JLabel durationLabel = new JLabel("Duration (min):");
                durationLabel.setFont(LABEL_FONT);
                typeSpecificPanel.add(durationLabel);
                durationMinutesField.setPreferredSize(new Dimension(100, 30));
                typeSpecificPanel.add(durationMinutesField);
                break;
            case "Quiz":
                JLabel estLabel = new JLabel("Duration (min):");
                estLabel.setFont(LABEL_FONT);
                typeSpecificPanel.add(estLabel);
                estimatedDurationField.setPreferredSize(new Dimension(80, 30));
                typeSpecificPanel.add(estimatedDurationField);
                JLabel diffLabel = new JLabel("Difficulty:");
                diffLabel.setFont(LABEL_FONT);
                typeSpecificPanel.add(diffLabel);
                difficultyLevelField.setPreferredSize(new Dimension(120, 30));
                typeSpecificPanel.add(difficultyLevelField);
                break;
        }

        typeSpecificPanel.revalidate();
        typeSpecificPanel.repaint();
    }

    private void refreshSubjectCheckboxes() {
        subjectPanel.removeAll();
        subjectCheckBoxes = new ArrayList<>();

        // Get all subject codes from specialties
        java.util.Set<String> allSubjectCodes = new java.util.HashSet<>();
        for (Specialty specialty : library.getSpecialties()) {
            for (Subject subject : specialty.getSubjects()) {
                allSubjectCodes.add(subject.getCode());
            }
        }

        // Create checkboxes
        for (String subjectCode : allSubjectCodes) {
            JCheckBox checkBox = new JCheckBox(subjectCode);
            checkBox.setFont(FIELD_FONT);
            subjectCheckBoxes.add(checkBox);
            subjectPanel.add(checkBox);
        }

        subjectPanel.revalidate();
        subjectPanel.repaint();
    }

    private void refreshMediaTable() {
        mediaTableModel.setRowCount(0);
        for (Media media : library.getAllMedia()) {
            Object[] row = {
                media.getId(),
                media.getTitle(),
                media.getAuthor(),
                media.getType(),
                media.getAccessCount()
            };
            mediaTableModel.addRow(row);
        }
    }

    private void refreshSubjectCombo() {
        subjectCombo.removeAllItems();
        for (Specialty specialty : library.getSpecialties()) {
            for (Subject subject : specialty.getSubjects()) {
                subjectCombo.addItem(subject.getCode());
            }
        }
    }

    private void updateStatisticsControls() {
        String reportType = (String) reportTypeCombo.getSelectedItem();
        boolean enableSubject = "By Subject".equals(reportType);
        boolean enableSpecialty = "By Specialty".equals(reportType);

        subjectCombo.setEnabled(enableSubject);
        specialtyField.setEnabled(enableSpecialty);
    }

    private class AddMediaActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                // Validate input
                String title = titleField.getText().trim();
                String author = authorField.getText().trim();
                String yearText = yearField.getText().trim();
                String description = descriptionField.getText().trim();

                if (title.isEmpty() || author.isEmpty() || yearText.isEmpty() || description.isEmpty()) {
                    JOptionPane.showMessageDialog(AdminFrame.this, "Please fill in all required fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int year = Integer.parseInt(yearText);
                String mediaType = ((String) mediaTypeCombo.getSelectedItem()).toLowerCase();

                // Prepare type-specific attributes
                Map<String, String> attributes = new HashMap<>();
                switch (mediaType) {
                    case "document":
                        String pages = numberOfPagesField.getText().trim();
                        if (pages.isEmpty()) {
                            JOptionPane.showMessageDialog(AdminFrame.this, "Please enter number of pages", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        attributes.put("numberOfPages", pages);
                        break;
                    case "video":
                        String duration = durationMinutesField.getText().trim();
                        if (duration.isEmpty()) {
                            JOptionPane.showMessageDialog(AdminFrame.this, "Please enter duration in minutes", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        attributes.put("durationMinutes", duration);
                        break;
                    case "quiz":
                        String estimatedDuration = estimatedDurationField.getText().trim();
                        String difficulty = difficultyLevelField.getText().trim();
                        if (estimatedDuration.isEmpty() || difficulty.isEmpty()) {
                            JOptionPane.showMessageDialog(AdminFrame.this, "Please enter duration and difficulty level", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        attributes.put("estimatedDuration", estimatedDuration);
                        attributes.put("difficultyLevel", difficulty);
                        break;
                }

                // Collect selected subject codes
                List<String> selectedSubjects = new ArrayList<>();
                for (JCheckBox checkBox : subjectCheckBoxes) {
                    if (checkBox.isSelected()) {
                        selectedSubjects.add(checkBox.getText());
                    }
                }

                // Create media using factory
                Media media = factoryManager.createMedia(mediaType, title, author, year, description, attributes, selectedSubjects);

                // Add to library (triggers observer notifications)
                library.addMedia(media);

                JOptionPane.showMessageDialog(AdminFrame.this, "Media added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Clear form
                clearAddMediaForm();
                refreshMediaTable();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Year must be a valid number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Error adding media: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearAddMediaForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        descriptionField.setText("");
        numberOfPagesField.setText("");
        durationMinutesField.setText("");
        estimatedDurationField.setText("");
        difficultyLevelField.setText("");

        for (JCheckBox checkBox : subjectCheckBoxes) {
            checkBox.setSelected(false);
        }
    }

    private void deleteSelectedMedia() {
        int selectedRow = mediaTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a media item to delete", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String mediaId = (String) mediaTableModel.getValueAt(selectedRow, 0);
        String mediaTitle = (String) mediaTableModel.getValueAt(selectedRow, 1);

        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete '" + mediaTitle + "'?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            Media mediaToDelete = library.findMediaById(mediaId);
            if (mediaToDelete != null) {
                library.removeMedia(mediaToDelete);
                refreshMediaTable();
                JOptionPane.showMessageDialog(this, "Media deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private class ExportActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Export File");

            String format = (String) exportFormatCombo.getSelectedItem();
            String extension = format.toLowerCase();
            fileChooser.setSelectedFile(new File("library_export." + extension));

            if (fileChooser.showSaveDialog(AdminFrame.this) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();

                try {
                    ExportContext exportContext = new ExportContext();
                    DataExporter exporter = format.equals("XML") ? new XMLExporter() : new CSVExporter();
                    exportContext.setExportStrategy(exporter);

                    exportContext.performExport(library.getAllMedia(), file.getAbsolutePath());

                    JOptionPane.showMessageDialog(AdminFrame.this,
                        "Data exported successfully to " + file.getName(),
                        "Export Successful",
                        JOptionPane.INFORMATION_MESSAGE);

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(AdminFrame.this,
                        "Error exporting data: " + ex.getMessage(),
                        "Export Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private class GenerateReportActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String reportType = (String) reportTypeCombo.getSelectedItem();
                String report = "";

                switch (reportType) {
                    case "By Subject":
                        String selectedSubject = (String) subjectCombo.getSelectedItem();
                        if (selectedSubject != null) {
                            // Find the subject
                            Subject subject = null;
                            for (Specialty specialty : library.getSpecialties()) {
                                for (Subject s : specialty.getSubjects()) {
                                    if (s.getCode().equals(selectedSubject)) {
                                        subject = s;
                                        break;
                                    }
                                }
                                if (subject != null) break;
                            }
                            if (subject != null) {
                                Map<Media, Integer> stats = statsGenerator.getMostAccessedMediaBySubject(subject);
                                report = reportFormatter.formatSubjectReport(subject, stats);
                            } else {
                                report = "Subject not found.";
                            }
                        } else {
                            report = "No subject selected.";
                        }
                        break;

                    case "By Specialty":
                        String specialtyName = specialtyField.getText().trim();
                        if (!specialtyName.isEmpty()) {
                            // Find the specialty
                            Specialty specialty = null;
                            for (Specialty s : library.getSpecialties()) {
                                if (s.getName().equals(specialtyName)) {
                                    specialty = s;
                                    break;
                                }
                            }
                            if (specialty != null) {
                                Map<Media, Integer> stats = statsGenerator.getMostAccessedMediaBySpecialty(specialty);
                                report = reportFormatter.formatSpecialtyReport(specialty, stats);
                            } else {
                                report = "Specialty '" + specialtyName + "' not found.";
                            }
                        } else {
                            report = "Please enter a specialty name.";
                        }
                        break;

                    case "Overall":
                        List<MediaStats> topMedia = statsGenerator.generateOverallReport();
                        Map<String, Object> librarySummary = statsGenerator.getLibrarySummary();
                        report = reportFormatter.formatOverallReport(topMedia, librarySummary);
                        break;
                }

                reportArea.setText(report);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(AdminFrame.this,
                    "Error generating report: " + ex.getMessage(),
                    "Report Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveReport() {
        if (reportArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No report to save", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Report");
        fileChooser.setSelectedFile(new File("library_report.txt"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(reportArea.getText());
                JOptionPane.showMessageDialog(this,
                    "Report saved successfully to " + file.getName(),
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                    "Error saving report: " + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveLibrary() {
        try {
            DataSerializer serializer = new DataSerializer();
            serializer.saveLibrary(library, "library_data.dat");
            JOptionPane.showMessageDialog(this,
                "Library saved successfully",
                "Save Successful",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error saving library: " + ex.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadLibrary() {
        int choice = JOptionPane.showConfirmDialog(this,
            "Loading will replace current library data. Continue?",
            "Confirm Load",
            JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            DataSerializer serializer = new DataSerializer();
            Library loadedLibrary = serializer.loadLibrary("library_data.dat");

            if (loadedLibrary != null) {
                // Clear current media and load from saved library
                List<Media> currentMedia = new ArrayList<>(library.getAllMedia());
                for (Media media : currentMedia) {
                    library.removeMedia(media);
                }

                for (Media media : loadedLibrary.getAllMedia()) {
                    library.addMedia(media);
                }

                refreshMediaTable();
                JOptionPane.showMessageDialog(this,
                    "Library loaded successfully",
                    "Load Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "No saved library found",
                    "Load Error",
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void logout() {
        // Close this frame and open login frame
        SwingUtilities.invokeLater(() -> {
            new LoginFrame(library).setVisible(true);
            dispose();
        });
    }
}
