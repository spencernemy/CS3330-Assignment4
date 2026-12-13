package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

/** Adapter pattern: the target interface the guild code expects. */
public interface NotificationChannel {
    String send(DeliveryPlan plan);
}
