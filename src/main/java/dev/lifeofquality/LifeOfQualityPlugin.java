package dev.lifeofquality;

import com.hypixel.hytale.server.core.command.system.CommandRegistry;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.lifeofquality.commands.FlySpeedCommand;

import javax.annotation.Nonnull;

/**
 * FlightSpeed - A simple plugin that adds /flyspeed command.
 */
public class LifeOfQualityPlugin extends JavaPlugin {

    public LifeOfQualityPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        CommandRegistry commands = getCommandRegistry();
        commands.registerCommand(new FlySpeedCommand());
    }
}
