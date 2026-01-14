package dev.flightspeed;

import com.hypixel.hytale.server.core.command.system.CommandRegistry;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.flightspeed.commands.FlySpeedCommand;

import javax.annotation.Nonnull;

/**
 * FlightSpeed - A simple plugin that adds /flyspeed command.
 */
public class FlightSpeedPlugin extends JavaPlugin {

    public FlightSpeedPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        CommandRegistry commands = getCommandRegistry();
        commands.registerCommand(new FlySpeedCommand());
    }
}
