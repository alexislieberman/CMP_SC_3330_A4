package edu.oop.guild.seal;

import java.util.Objects;

/** A glowing stone seal used in the Underground Market. */
public class GlowStoneSeal implements PackageSeal {
    private static final String SYMBOL = "◆";
    private static final int DURABILITY = 12;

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
