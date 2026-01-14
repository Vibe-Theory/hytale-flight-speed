package dev.lifeofquality;

import com.hypixel.hytale.server.core.command.system.CommandSender;

import javax.annotation.Nonnull;

/**
 * Permission constants and helpers for FlightSpeed plugin.
 */
public final class Permissions {

    public static final String FLYSPEED = "flightspeed.use";
    public static final String FLYSPEED_ALT = "fs.use";

    private Permissions() {}

    /**
     * Check if sender has permission using either format.
     */
    public static boolean has(@Nonnull CommandSender sender, @Nonnull String fullPerm, @Nonnull String altPerm) {
        return sender.hasPermission(fullPerm) || sender.hasPermission(altPerm);
    }
}
