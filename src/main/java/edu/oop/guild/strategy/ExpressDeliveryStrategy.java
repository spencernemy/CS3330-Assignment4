package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 25 + 2 * request.getWeightKg()
                + 4 * request.getDistanceLeagues();

        if (request.isFragile()) {
            cost += 10;
        }

        return cost;
    }
}