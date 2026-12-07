package edu.oop.guild.model;

import java.util.Objects;

/**
 * An immutable request to deliver one package to a realm.
 */
public class DeliveryRequest {
    private final PackageType packageType;
    private final int weightKg;
    private final int distanceLeagues;
    private final RealmType destinationRealm;
    private final boolean fragile;

    public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues,
                           RealmType destinationRealm, boolean fragile) {
        this.packageType = Objects.requireNonNull(packageType, "packageType must not be null");
        this.weightKg = requirePositive(weightKg, "weightKg");
        this.distanceLeagues = requirePositive(distanceLeagues, "distanceLeagues");
        this.destinationRealm = Objects.requireNonNull(destinationRealm, "destinationRealm must not be null");
        this.fragile = fragile;
    }

    private static int requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than 0");
        }
        return value;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    public int getWeightKg() {
        return weightKg;
    }

    public int getDistanceLeagues() {
        return distanceLeagues;
    }

    public RealmType getDestinationRealm() {
        return destinationRealm;
    }

    public boolean isFragile() {
        return fragile;
    }
}
