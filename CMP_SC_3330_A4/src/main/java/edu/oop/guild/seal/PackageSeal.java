package edu.oop.guild.seal;

import java.util.Objects;

/**
 * A realm-specific seal that decorates a package label.
 */
public abstract class PackageSeal {
	private final String symbol;
	private final int durability;
	
	protected PackageSeal(String symbol, int durability) {
		this.symbol = symbol;
		this.durability = durability;
	}
	
	public String apply(String label) {
		Objects.requireNonNull(label, "label must not be null");
		return symbol + " " + label + " " + symbol;
	}

	public int durability() {
		return durability;
	}
}
