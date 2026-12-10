package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Strategy pattern: each implementation is a different pricing algorithm.
 */
public interface DeliveryCostStrategy {
    int estimateCoins(DeliveryRequest request);
}
