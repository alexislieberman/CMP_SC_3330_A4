package edu.oop.guild.model;

/**
 * The fantasy realms the guild delivers to.
 */
public enum RealmType {
    SKY("Sky Kingdom"),
    UNDERGROUND("Underground Market");

    private final String displayName;

    RealmType(String displayName) {
        this.displayName = displayName;
    }

    /** Returns the name of the realm as shown to customers. */
    public String displayName() {
        return displayName;
    }
}
