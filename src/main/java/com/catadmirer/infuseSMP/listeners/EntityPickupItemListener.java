package com.catadmirer.infuseSMP.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.inventory.ItemStack;

import com.catadmirer.infuseSMP.Infuse;
import com.catadmirer.infuseSMP.effects.InfuseEffect;
import com.catadmirer.infuseSMP.managers.ParticleManager;

public class EntityPickupItemListener implements Listener {
    @EventHandler
    public void onPickup(EntityPickupItemEvent event) {
        ItemStack item = event.getItem().getItemStack();
        InfuseEffect effect = InfuseEffect.getEffect(item);
        if (effect == null) return;
        ParticleManager.dropEffect(Infuse.getInstance(), true, effect, event.getEntity().getLocation());
    }
}
