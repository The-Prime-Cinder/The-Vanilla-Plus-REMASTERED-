# VPlus (starter)

A minimal Paper plugin adding two custom "vanilla+" weapons with real custom
enchant behavior (not just NBT flavor text):

- **Reaper's Edge** (netherite sword) — *Vampiric* enchant: heals the
  attacker for a % of damage dealt on hit (15% per level).
- **Stormcaller** (trident) — *Voltaic* enchant: chance on hit to strike the
  target with a lightning visual + bonus damage (10% chance per level).

## How it works

Custom enchants aren't registered as real vanilla `Enchantment` objects —
Paper/Spigot doesn't support adding new ones at runtime pre-1.21.5's
data-driven enchantments (and even those require registry/datapack-level
setup, not plugin code). Instead:

1. `WeaponFactory` builds the `ItemStack`, sets display name/lore, and tags
   it with a `PersistentDataContainer` entry (e.g. `vampiric_level: 3`).
2. `CombatListener` listens for `EntityDamageByEntityEvent`, reads the tag
   off whatever the attacking player is holding, and applies the actual
   effect (heal, lightning, etc.) in code.

This means the "enchant" is really just data + a listener — which is also
why it's easy to add more: pick a new PDC key, add a case to `WeaponFactory`,
and add a branch in `CombatListener`.

## Build

Requires Maven and JDK 21.

```bash
mvn clean package
```

Output: `target/vplus.jar`

**Before building**, check the `paper-api` version in `pom.xml` matches your
server's Minecraft version (currently set to `1.21.1-R0.1-SNAPSHOT`).

## Install

1. Drop `vplus.jar` into your server's `plugins/` folder.
2. Restart the server.
3. Give yourself permission (or run as server console/op):
   ```
   /op YourName
   ```
4. In-game:
   ```
   /vgive reapers_edge 3
   /vgive stormcaller 5
   ```

## Extending this

Ideas for next steps:
- Add more weapons to `WeaponFactory` (custom bows, axes, maces).
- Add more enchant types — armor-side ones would hook into
  `EntityDamageEvent` (damage taken) instead of `EntityDamageByEntityEvent`.
- Add a crafting recipe or loot table drop instead of only `/vgive`, so
  players earn these in survival instead of via command.
- Persist custom item definitions in a config.yml so server owners can
  tweak levels/effects without recompiling.
