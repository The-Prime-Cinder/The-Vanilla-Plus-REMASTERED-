package com.example.vplus.listeners;

import com.example.vplus.VPlusPlugin;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Random;

/**
 * Reads the PersistentDataContainer tags set by WeaponFactory and applies the
 * actual gameplay effect whenever a player hits something with a tagged weapon.
 */
public final class CombatListener implements Listener {

    private final VPlusPlugin plugin;
    private final Random random = new Random();

    public CombatListener(VPlusPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (!(event.getEntity() instanceof LivingEntity victim)) return;

        ItemStack weapon = attacker.getInventory().getItemInMainHand();
        ItemMeta meta = weapon.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        Integer vampiricLevel = pdc.get(plugin.getVampiricKey(), PersistentDataType.INTEGER);
        if (vampiricLevel != null && vampiricLevel > 0) {
            applyVampiric(attacker, event.getFinalDamage(), vampiricLevel);
        }

        Integer voltaicLevel = pdc.get(plugin.getVoltaicKey(), PersistentDataType.INTEGER);
        if (voltaicLevel != null && voltaicLevel > 0) {
            applyVoltaic(victim, voltaicLevel);
        }
    }

    private void applyVampiric(Player attacker, double damageDealt, int level) {
        // 15% lifesteal per level, capped at 100% to avoid absurd overheal on high levels
        double healFraction = Math.min(0.15 * level, 1.0);
        double healAmount = damageDealt * healFraction;

        double newHealth = Math.min(
                attacker.getHealth() + healAmount,
                attacker.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH).getValue()
        );
        attacker.setHealth(newHealth);
    }

    private void applyVoltaic(LivingEntity victim, int level) {
        // 10% chance per level to strike a visual/damage lightning bolt that does NOT set fires
        // or affect terrain (strikeLightningEffect is purely visual + we apply damage ourselves).
        double chance = Math.min(0.10 * level, 0.75);
        if (random.nextDouble() > chance) return;

        victim.getWorld().strikeLightningEffect(victim.getLocation());
        victim.damage(2.0 * level);
    }
}
