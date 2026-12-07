package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 20 + 2 * request.getWeightKg()
                + 2 * request.getDistanceLeagues();

        if (request.getPackageType() == PackageType.POTION) {
            cost += 5;
        } else if (request.getPackageType() == PackageType.ARTIFACT) {
            cost += 17;
        }

        return cost;
    }
}