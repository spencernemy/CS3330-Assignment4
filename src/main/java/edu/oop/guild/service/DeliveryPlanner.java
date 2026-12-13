package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.strategy.DeliveryCostStrategy;

import java.util.Objects;

/**
 * Ties the patterns together:
 *  - Abstract Factory (RealmFactory) supplies the courier and the seal
 *  - Strategy (DeliveryCostStrategy) supplies the price
 *  - Singleton (GuildLog) records successful plans
 */
public class DeliveryPlanner {
    private final RealmFactory realmFactory;
    private final DeliveryCostStrategy costStrategy;
    private final GuildLog log;

    public DeliveryPlanner(RealmFactory realmFactory, DeliveryCostStrategy costStrategy, GuildLog log) {
        this.realmFactory = Objects.requireNonNull(realmFactory, "realmFactory");
        this.costStrategy = Objects.requireNonNull(costStrategy, "costStrategy");
        this.log = Objects.requireNonNull(log, "log");
    }

    public DeliveryPlan plan(DeliveryRequest request) {
        Objects.requireNonNull(request, "request");

        Creature courier = realmFactory.createCourier();
        if (!courier.canCarry(request)) {
            throw new IllegalStateException(courier.name() + " cannot carry this delivery");
        }

        String label = request.getPackageType().label()
                + " to " + request.getDestinationRealm().displayName();
        String sealedLabel = realmFactory.createSeal().apply(label);
        int price = costStrategy.estimateCoins(request);

        DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);
        log.record(plan.summary());
        return plan;
    }
}
