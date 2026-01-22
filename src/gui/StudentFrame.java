package gui;

import models.*;
import strategies.filters.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * StudentFrame provides the main interface for students to search and view library media.
 * Features include searching by different criteria, viewing media details, and notifications.
 */
public class StudentFrame extends JFrame {
    private Library library;
    private Student student;

    // Define fonts for consistent sizing
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 20);
    private static final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 16);
    private static final Font FIELD_FONT = new Font("Arial", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font LIST_FONT = new Font("Arial", Font.PLAIN, 15);
    private static final Font DETAILS_FONT = new Font("Monospaced", Font.PLAIN, 14);
    private static final Font MENU_FONT = new Font("Arial", Font.PLAIN, 14);
    private static final Font NOTIFICATION_FONT = new Font("Arial", Font.PLAIN, 13);

    // GUI components
    private JComboBox<String> filterComboBox;
    private JTextField searchField;
    private JButton searchButton;
    private DefaultListModel<String> resultsListModel;
    private JList<String> resultsList;
    private JTextArea detailsArea;
    private JButton viewButton;
    private DefaultListModel<String> notificationsListModel;
    private JList<String> notificationsList;

    // Current search results
    private List<Media> currentResults;

    public StudentFrame(Library library, Student student) {
        this.library = library;
        this.student = student;

        // Register student as observer for notifications
        if (!library.getStudents().contains(student)) {
            library.addStudent(student);
        }
        library.attach(student);

        initializeGUI();
        loadNotifications();
    }

    private void initializeGUI() {
        setTitle("University Library - Welcome " + student.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setMinimumSize(new Dimension(1000, 700));

        // Create menu bar
        createMenuBar();

        // Create panels
        createNorthPanel();
        createCenterPanel();
        createSouthPanel();
        createEastPanel();

        // Set size and position
        setSize(1200, 800);
        setLocationRelativeTo(null);

        // Initial search to show all media
        performSearch();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setFont(MENU_FONT);

        // File menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setFont(MENU_FONT);

        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.setFont(MENU_FONT);
        logoutItem.addActionListener(e -> logout());
        fileMenu.add(logoutItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void createNorthPanel() {
        JPanel northPanel = new JPanel(new GridBagLayout());
        TitledBorder border = BorderFactory.createTitledBorder("Search Media");
        border.setTitleFont(TITLE_FONT);
        northPanel.setBorder(border);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Filter label
        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setFont(LABEL_FONT);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        northPanel.add(filterLabel, gbc);

        // Filter type combo box
        String[] filterTypes = {"By Title", "By Author", "By Subject", "By Specialty"};
        filterComboBox = new JComboBox<>(filterTypes);
        filterComboBox.setFont(FIELD_FONT);
        filterComboBox.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 1;
        gbc.weightx = 0;
        northPanel.add(filterComboBox, gbc);

        // Search label
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(LABEL_FONT);
        gbc.gridx = 2;
        gbc.weightx = 0;
        northPanel.add(searchLabel, gbc);

        // Search field
        searchField = new JTextField(30);
        searchField.setFont(FIELD_FONT);
        searchField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 3;
        gbc.weightx = 1.0;
        northPanel.add(searchField, gbc);

        // Search button
        searchButton = new JButton("Search");
        searchButton.setFont(BUTTON_FONT);
        searchButton.setPreferredSize(new Dimension(100, 35));
        searchButton.addActionListener(new SearchActionListener());
        gbc.gridx = 4;
        gbc.weightx = 0;
        northPanel.add(searchButton, gbc);

        // Add Enter key support for search field
        searchField.addActionListener(new SearchActionListener());

        // Clear button
        JButton clearButton = new JButton("Show All");
        clearButton.setFont(BUTTON_FONT);
        clearButton.setPreferredSize(new Dimension(100, 35));
        clearButton.addActionListener(e -> {
            searchField.setText("");
            performSearch();
        });
        gbc.gridx = 5;
        northPanel.add(clearButton, gbc);

        add(northPanel, BorderLayout.NORTH);
    }

    private void createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        TitledBorder border = BorderFactory.createTitledBorder("Search Results");
        border.setTitleFont(TITLE_FONT);
        centerPanel.setBorder(border);

        // Results list
        resultsListModel = new DefaultListModel<>();
        resultsList = new JList<>(resultsListModel);
        resultsList.setFont(LIST_FONT);
        resultsList.setFixedCellHeight(30);
        resultsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resultsList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateDetails();
            }
        });

        JScrollPane resultsScrollPane = new JScrollPane(resultsList);
        resultsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        centerPanel.add(resultsScrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void createSouthPanel() {
        JPanel southPanel = new JPanel(new BorderLayout(10, 10));
        TitledBorder border = BorderFactory.createTitledBorder("Media Details");
        border.setTitleFont(TITLE_FONT);
        southPanel.setBorder(border);
        southPanel.setPreferredSize(new Dimension(0, 250));

        // Details area
        detailsArea = new JTextArea(8, 50);
        detailsArea.setEditable(false);
        detailsArea.setFont(DETAILS_FONT);
        detailsArea.setBackground(new Color(250, 250, 250));
        detailsArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane detailsScrollPane = new JScrollPane(detailsArea);
        detailsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        southPanel.add(detailsScrollPane, BorderLayout.CENTER);

        // View button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        viewButton = new JButton("View Media");
        viewButton.setFont(BUTTON_FONT);
        viewButton.setPreferredSize(new Dimension(150, 40));
        viewButton.setEnabled(false);
        viewButton.addActionListener(new ViewActionListener());
        buttonPanel.add(viewButton);

        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void createEastPanel() {
        JPanel eastPanel = new JPanel(new BorderLayout(10, 10));
        TitledBorder border = BorderFactory.createTitledBorder("Notifications");
        border.setTitleFont(TITLE_FONT);
        eastPanel.setBorder(border);
        eastPanel.setPreferredSize(new Dimension(300, 0));

        // Notifications list
        notificationsListModel = new DefaultListModel<>();
        notificationsList = new JList<>(notificationsListModel);
        notificationsList.setFont(NOTIFICATION_FONT);
        notificationsList.setFixedCellHeight(25);
        notificationsList.setVisibleRowCount(15);

        JScrollPane notificationsScrollPane = new JScrollPane(notificationsList);
        notificationsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        eastPanel.add(notificationsScrollPane, BorderLayout.CENTER);

        // Clear notifications button
        JButton clearNotificationsButton = new JButton("Clear Notifications");
        clearNotificationsButton.setFont(BUTTON_FONT);
        clearNotificationsButton.setPreferredSize(new Dimension(150, 35));
        clearNotificationsButton.addActionListener(e -> {
            student.getNotifications().clear();
            loadNotifications();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(clearNotificationsButton);
        eastPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(eastPanel, BorderLayout.EAST);
    }

    private class SearchActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            performSearch();
        }
    }

    private void performSearch() {
        String searchTerm = searchField.getText().trim();
        String filterType = (String) filterComboBox.getSelectedItem();

        // Get all media
        List<Media> allMedia = library.getAllMedia();

        // If search term is empty, show all media
        if (searchTerm.isEmpty()) {
            currentResults = allMedia;
        } else {
            // Create appropriate filter strategy
            FilterContext filterContext = new FilterContext();
            MediaFilter filter = createFilterStrategy(filterType);
            filterContext.setFilterStrategy(filter);

            // Execute filter
            currentResults = filterContext.executeFilter(allMedia, searchTerm);
        }

        // Update results list
        updateResultsList();
    }

    private MediaFilter createFilterStrategy(String filterType) {
        switch (filterType) {
            case "By Title":
                return new FilterByTitle();
            case "By Author":
                return new FilterByAuthor();
            case "By Subject":
                return new FilterBySubject();
            case "By Specialty":
                return new FilterBySpecialty();
            default:
                return new FilterByTitle(); // Default fallback
        }
    }

    private void updateResultsList() {
        resultsListModel.clear();

        if (currentResults == null || currentResults.isEmpty()) {
            resultsListModel.addElement("No media found");
            return;
        }

        for (Media media : currentResults) {
            String displayText = String.format("%s: %s - %s",
                media.getId(), media.getTitle(), media.getType());
            resultsListModel.addElement(displayText);
        }

        // Clear details when results change
        detailsArea.setText("");
        viewButton.setEnabled(false);
    }

    private void updateDetails() {
        int selectedIndex = resultsList.getSelectedIndex();

        if (selectedIndex == -1 || currentResults == null ||
            selectedIndex >= currentResults.size()) {
            detailsArea.setText("");
            viewButton.setEnabled(false);
            return;
        }

        Media selectedMedia = currentResults.get(selectedIndex);
        StringBuilder details = new StringBuilder();

        details.append("ID: ").append(selectedMedia.getId()).append("\n");
        details.append("Title: ").append(selectedMedia.getTitle()).append("\n");
        details.append("Author: ").append(selectedMedia.getAuthor()).append("\n");
        details.append("Year: ").append(selectedMedia.getYear()).append("\n");
        details.append("Type: ").append(selectedMedia.getType()).append("\n");
        details.append("Access Count: ").append(selectedMedia.getAccessCount()).append("\n");
        details.append("Subject Codes: ").append(selectedMedia.getSubjectCodes()).append("\n");

        // Add type-specific details
        if (selectedMedia instanceof Document) {
            Document doc = (Document) selectedMedia;
            details.append("Pages: ").append(doc.getNumberOfPages()).append("\n");
        } else if (selectedMedia instanceof VideoSession) {
            VideoSession video = (VideoSession) selectedMedia;
            details.append("Duration: ").append(video.getDurationMinutes()).append(" minutes\n");
        } else if (selectedMedia instanceof OnlineQuiz) {
            OnlineQuiz quiz = (OnlineQuiz) selectedMedia;
            details.append("Duration: ").append(quiz.getEstimatedDuration()).append(" minutes\n");
            details.append("Difficulty: ").append(quiz.getDifficultyLevel()).append("\n");
        }

        detailsArea.setText(details.toString());
        viewButton.setEnabled(true);
    }

    private class ViewActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedIndex = resultsList.getSelectedIndex();

            if (selectedIndex == -1 || currentResults == null ||
                selectedIndex >= currentResults.size()) {
                return;
            }

            Media selectedMedia = currentResults.get(selectedIndex);

            // Call view() method which increments access count and returns description
            String description = selectedMedia.view();

            // Show description in dialog with larger font
            JTextArea textArea = new JTextArea(description);
            textArea.setFont(DETAILS_FONT);
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);
            textArea.setEditable(false);
            textArea.setRows(10);
            textArea.setColumns(60);
            textArea.setMargin(new Insets(10, 10, 10, 10));

            JScrollPane scrollPane = new JScrollPane(textArea);

            JOptionPane.showMessageDialog(StudentFrame.this, scrollPane,
                "Viewing: " + selectedMedia.getTitle(),
                JOptionPane.INFORMATION_MESSAGE);

            // Update details to show new access count
            updateDetails();
        }
    }

    private void loadNotifications() {
        notificationsListModel.clear();

        List<String> notifications = student.getNotifications();
        if (notifications.isEmpty()) {
            notificationsListModel.addElement("No notifications");
        } else {
            for (String notification : notifications) {
                // Wrap long notifications
                if (notification.length() > 40) {
                    String[] words = notification.split(" ");
                    StringBuilder wrapped = new StringBuilder("<html>");
                    StringBuilder line = new StringBuilder();

                    for (String word : words) {
                        if (line.length() + word.length() > 40) {
                            wrapped.append(line.toString()).append("<br>");
                            line = new StringBuilder(word + " ");
                        } else {
                            line.append(word).append(" ");
                        }
                    }
                    wrapped.append(line.toString()).append("</html>");
                    notificationsListModel.addElement(wrapped.toString());
                } else {
                    notificationsListModel.addElement(notification);
                }
            }
        }
    }

    /**
     * Refresh notifications (can be called when new media is added)
     */
    public void refreshNotifications() {
        SwingUtilities.invokeLater(() -> loadNotifications());
    }

    private void logout() {
        // Close this frame and open login frame
        SwingUtilities.invokeLater(() -> {
            new LoginFrame(library).setVisible(true);
            dispose();
        });
    }
}
