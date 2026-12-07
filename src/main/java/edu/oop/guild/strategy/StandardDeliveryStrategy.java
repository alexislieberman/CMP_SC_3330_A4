package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

/**
 * Standard price: a base fee, plus 1 coin per kg, plus 2 coins per league,
 * plus a surcharge for fragile packages.
 */
public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 10;
    private static final int COINS_PER_KG = 1;
    private static final int COINS_PER_LEAGUE = 2;
    private static final int FRAGILE_SURCHARGE = 5;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int price = BASE_FEE
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues();
        if (request.isFragile()) {
            price += FRAGILE_SURCHARGE;
        }
        return price;
    }
}
