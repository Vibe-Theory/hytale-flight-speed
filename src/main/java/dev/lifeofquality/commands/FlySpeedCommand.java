package dev.lifeofquality.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.MovementSettings;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.lifeofquality.Permissions;

import javax.annotation.Nonnull;

/**
 * /flyspeed <multiplier> - Set flight speed multiplier (default is 1.0 = 10.32 units)
 */
public class FlySpeedCommand extends AbstractPlayerCommand {

    private static final float DEFAULT_FLY_SPEED = 10.32f;

    @Nonnull
    private final RequiredArg<Float> speedArg;

    public FlySpeedCommand() {
        super("flyspeed", "Set your flight speed multiplier");
        this.speedArg = withRequiredArg("multiplier", "Speed multiplier (1.0 = default)", ArgTypes.FLOAT);
        addAliases("fs");
        requirePermission("flightspeed.use");
    }

    @Override
    protected void execute(@Nonnull CommandContext context, @Nonnull Store<EntityStore> store,
                          @Nonnull Ref<EntityStore> ref, @Nonnull PlayerRef playerRef, @Nonnull World world) {

        float multiplier = speedArg.get(context);

        // Clamp to reasonable values
        if (multiplier < 0.1f) multiplier = 0.1f;
        if (multiplier > 50.0f) multiplier = 50.0f;

        // Get movement manager component
        MovementManager movementManager = (MovementManager) store.getComponent(ref, MovementManager.getComponentType());
        if (movementManager == null) {
            context.sendMessage(Message.raw("Could not access movement settings."));
            return;
        }

        // Update fly speed
        MovementSettings settings = movementManager.getSettings();
        float newSpeed = DEFAULT_FLY_SPEED * multiplier;
        settings.horizontalFlySpeed = newSpeed;
        settings.verticalFlySpeed = newSpeed;

        // Send update to client
        movementManager.update(playerRef.getPacketHandler());

        context.sendMessage(Message.raw("Flight speed set to " + multiplier + "x (" + newSpeed + " units)"));
    }

    @Override
    public boolean hasPermission(@Nonnull CommandSender sender) {
        return Permissions.has(sender, Permissions.FLYSPEED, Permissions.FLYSPEED_ALT);
    }
}
