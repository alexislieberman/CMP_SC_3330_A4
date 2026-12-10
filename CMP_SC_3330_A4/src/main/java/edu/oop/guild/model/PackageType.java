package edu.oop.guild.model;

/**
 * The kinds of packages the guild can deliver.
 */
public enum PackageType {
    FOOD("Snack crate"),
    POTION("Potion case"),
    ARTIFACT("Ancient artifact");

    private final String label;

    PackageType(String label) {
        this.label = label;
    }

    /** Returns the student-friendly label for this package type. */
    public String label() {
        return label;
    }
}
