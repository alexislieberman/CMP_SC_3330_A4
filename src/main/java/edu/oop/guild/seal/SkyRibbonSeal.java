package edu.oop.guild.seal;

import java.util.Objects;

/** A cloud ribbon seal used in the Sky Kingdom. */
public class SkyRibbonSeal implements PackageSeal {
    private static final String SYMBOL = "☁";
    private static final int DURABILITY = 7;

    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label must not be null");
        return SYMBOL + " " + label + " " + SYMBOL;
    }

    @Override
    public int durability() {
        return DURABILITY;
    }
}
