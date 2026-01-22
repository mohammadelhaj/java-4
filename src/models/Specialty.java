package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Specialty class represents an academic specialty/major that contains subjects.
 * This is the top level of the Composite pattern implementation:
 * Specialty -> Subject -> Media
 * A specialty contains multiple subjects, each containing multiple media items.
 */
public class Specialty implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private ArrayList<Subject> subjects;

    public Specialty(String name) {
        this.name = name;
        this.subjects = new ArrayList<>();
    }

    /**
     * Adds a subject to this specialty.
     * @param subject The subject to add
     */
    public void addSubject(Subject subject) {
        if (subject != null && !subjects.contains(subject)) {
            subjects.add(subject);
        }
    }

    /**
     * Gets a copy of the subjects list to preserve encapsulation.
     * @return List of subjects
     */
    public List<Subject> getSubjects() {
        return new ArrayList<>(subjects);
    }

    /**
     * Finds a subject by its code.
     * @param code The subject code to search for
     * @return The subject if found, null otherwise
     */
    public Subject findSubjectByCode(String code) {
        for (Subject subject : subjects) {
            if (subject.getCode().equals(code)) {
                return subject;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("Specialty: %s - %d subjects", name, subjects.size());
    }
}