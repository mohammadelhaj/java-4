package models;

import java.util.List;

/**
 * Document class represents textual media such as books, articles, or papers.
 * Extends the abstract Media class and adds specific attributes for documents.
 */
public class Document extends Media {
    private static final long serialVersionUID = 1L;

    private int numberOfPages;

    public Document(String id, String title, String author, int year, String description, int numberOfPages) {
        super(id, title, author, year, description);
        this.numberOfPages = numberOfPages;
    }

    public Document(String id, String title, String author, int year, String description, int numberOfPages, List<String> subjectCodes) {
        super(id, title, author, year, description, subjectCodes);
        this.numberOfPages = numberOfPages;
    }

    @Override
    public String getType() {
        return "Document";
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %d pages", numberOfPages);
    }
}