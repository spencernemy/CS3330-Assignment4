package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Singleton: one shared log for the whole guild. */
public final class GuildLog {
    private static final GuildLog INSTANCE = new GuildLog();

    private final List<String> entries = new ArrayList<>();

    private GuildLog() {
    }

    public static GuildLog getInstance() {
        return INSTANCE;
    }

    public void record(String entry) {
        entries.add(Objects.requireNonNull(entry, "entry"));
    }

    public List<String> entries() {
        return Collections.unmodifiableList(entries);
    }

    public int size() {
        return entries.size();
    }

    public void clear() {
        entries.clear();
    }
}
