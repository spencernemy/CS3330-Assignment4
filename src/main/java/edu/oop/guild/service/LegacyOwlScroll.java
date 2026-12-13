package edu.oop.guild.notification;

/** Adapter pattern: the adaptee, an old API with an incompatible method. */
public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient must not be blank");
        }
        if (inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("Inscription must not be blank");
        }
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}
