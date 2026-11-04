package com.alexxxander.alexscheduler;

import java.util.Locale;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;

public final class AlexSchedulerPlaceholders extends PlaceholderExpansion {
    private final AlexSchedulerPlugin plugin;

    public AlexSchedulerPlaceholders(AlexSchedulerPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getIdentifier() {
        return "alexscheduler";
    }

    @Override
    public String getAuthor() {
        return String.join(", ", plugin.getDescription().getAuthors());
    }

    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, String params) {
        if (params == null) {
            return "";
        }

        return plugin.resolvePlaceholderValue(params.trim().toLowerCase(Locale.ROOT));
    }
}
