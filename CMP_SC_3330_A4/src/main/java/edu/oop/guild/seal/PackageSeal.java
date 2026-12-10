package edu.oop.guild.seal;

/**
 * A realm-specific seal that decorates a package label.
 */
public interface PackageSeal {
    String apply(String label);

    int durability();
}
