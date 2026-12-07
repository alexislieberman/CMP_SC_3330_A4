package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

/**
 * Express price: double the standard price, plus a rush fee.
 */
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    private static final int SPEED_MULTIPLIER = 2;
    private static final int RUSH_FEE = 5;

    private final DeliveryCostStrategy standardPricing = new StandardDeliveryStrategy();

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return SPEED_MULTIPLIER * standardPricing.estimateCoins(request) + RUSH_FEE;
    }
}
