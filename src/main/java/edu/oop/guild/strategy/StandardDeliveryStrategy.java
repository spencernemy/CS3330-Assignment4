package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 10 + request.getWeightKg()
                + 2 * request.getDistanceLeagues();

        if (request.isFragile()) {
            cost += 5;
        }

        return cost;
    }
}