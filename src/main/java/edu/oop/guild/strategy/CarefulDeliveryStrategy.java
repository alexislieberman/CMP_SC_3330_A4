package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Careful price: the standard price plus a handling fee that depends on
 * how delicate the package type is.
 */
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final Map<PackageType, Integer> HANDLING_FEES = new EnumMap<>(PackageType.class);

    static {
        HANDLING_FEES.put(PackageType.FOOD, 12);
        HANDLING_FEES.put(PackageType.POTION, 17);
        HANDLING_FEES.put(PackageType.ARTIFACT, 29);
    }

    private final DeliveryCostStrategy standardPricing = new StandardDeliveryStrategy();

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return standardPricing.estimateCoins(request) + HANDLING_FEES.get(request.getPackageType());
    }
}
