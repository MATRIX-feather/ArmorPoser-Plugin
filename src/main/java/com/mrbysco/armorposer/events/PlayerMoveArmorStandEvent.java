package com.mrbysco.armorposer.events;

import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerMoveArmorStandEvent extends PlayerEvent implements Cancellable {

    private static final HandlerList handlers = new HandlerList();
    public static HandlerList getHandlerList() { return handlers; }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    private final Location targetLocation;
    public Location getTargetLocation() {
        return targetLocation;
    }

    private final ArmorStand armorStand;
    public ArmorStand getArmorStand() {
        return armorStand;
    }

    public PlayerMoveArmorStandEvent(Player player, ArmorStand targetArmorStand, Location targetLocation) {
        super(player);
        this.targetLocation = targetLocation;
        this.armorStand = targetArmorStand;
    }

    private boolean cancelled;

    /**
     * Gets the cancellation state of this event. A cancelled event will not
     * be executed in the server, but will still pass to other plugins
     *
     * @return {@code true} if this event is cancelled
     */
    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    /**
     * Sets the cancellation state of this event. A cancelled event will not
     * be executed in the server, but will still pass to other plugins.
     *
     * @param cancel {@code true} if you wish to cancel this event
     */
    @Override
    public void setCancelled(boolean cancel) {
        cancelled = cancel;
    }
}
