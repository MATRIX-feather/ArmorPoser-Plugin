package com.mrbysco.armorposer.events;

import com.mrbysco.armorposer.handler.SwapHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerSwapArmorStandEvent extends PlayerEvent implements Cancellable {

    private static final HandlerList handlers = new HandlerList();
    public static HandlerList getHandlerList() { return handlers; }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    private final ArmorStand armorStand;
    public ArmorStand getArmorStand() {
        return armorStand;
    }

    private final SwapHandler.Action action;
    public SwapHandler.Action getSwapAction()
    {
        return action;
    }

    public PlayerSwapArmorStandEvent(Player player, ArmorStand targetArmorStand, SwapHandler.Action action) {
        super(player);
        this.action = action;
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
