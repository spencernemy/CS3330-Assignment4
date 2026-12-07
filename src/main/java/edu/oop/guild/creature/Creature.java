package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

public abstract class Creature {

    public abstract String name();

    public abstract int carryingCapacityKg();

    public abstract RealmType nativeRealm();

    public boolean canCarry(DeliveryRequest request) {
        if (request == null) {
            throw new NullPointerException();
        }

        return request.getWeightKg() <= carryingCapacityKg()
                && request.getDestinationRealm() == nativeRealm();
    }
}