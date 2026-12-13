package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

import java.util.Objects;

/** Adapter pattern: lets a LegacyOwlScroll be used as a NotificationChannel. */
public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll legacyOwlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
        this.legacyOwlScroll = Objects.requireNonNull(legacyOwlScroll, "legacyOwlScroll");
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan, "plan");

        String recipient = plan.getRequest().getDestinationRealm().displayName();
        return legacyOwlScroll.dispatchScroll(recipient, plan.summary());
    }
}
