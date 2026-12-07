package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

import java.util.Objects;

/**
 * Base class for every courier creature. Subclasses supply their own name,
 * carrying capacity, and home realm; the carrying rule is shared.
 */
public abstract class Creature {
    private final String name;
    private final int carryingCapacityKg;
    private final RealmType nativeRealm;

    protected Creature(String name, int carryingCapacityKg, RealmType nativeRealm) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.carryingCapacityKg = carryingCapacityKg;
        this.nativeRealm = Objects.requireNonNull(nativeRealm, "nativeRealm must not be null");
    }

    public String name() {
        return name;
    }

    public int carryingCapacityKg() {
        return carryingCapacityKg;
    }

    public RealmType nativeRealm() {
        return nativeRealm;
    }

    /**
     * A creature can carry a request only inside its own realm and only up to its capacity.
     */
    public boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return request.getDestinationRealm() == nativeRealm
                && request.getWeightKg() <= carryingCapacityKg;
    }
}
