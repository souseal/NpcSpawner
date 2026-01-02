package me.npcspawner.npcspawner.manager;

import br.seuplugin.npcspawner.model.NpcMob;
import org.bukkit.Chunk;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class MobManager {
    private final FlagManager flagManager;

    public MobManager(FlagManager flagManager) {
        this.flagManager = flagManager;
    }

    public void spawnMob(NpcMob npcMob) {
        removeEntity(npcMob);

        Chunk chunk = npcMob.getLocation().getChunk();
        if (!chunk.isLoaded()) {
            chunk.load();
        }

        Entity entity = npcMob.getLocation().getWorld().spawnEntity(npcMob.getLocation(), npcMob.getType());

        if (entity instanceof LivingEntity) {
            LivingEntity living = (LivingEntity) entity;
            living.setAI(false);
            living.setCollidable(false);
            living.setInvulnerable(true);
            living.setRemoveWhenFarAway(false);

            if (npcMob.getCustomName() != null) {
                living.setCustomName(npcMob.getCustomName().replace("&", "§"));
                living.setCustomNameVisible(true);
            }
        }

        npcMob.setEntityUuid(entity.getUniqueId());
    }

    public void spawnAll() {
        for (NpcMob mob : flagManager.getAllNpcs().values()) {
            spawnMob(mob);
        }
    }

    public void removeAllEntities() {
        for (NpcMob mob : flagManager.getAllNpcs().values()) {
            removeEntity(mob);
        }
    }

    private void removeEntity(NpcMob mob) {
        if (mob.getEntityUuid() != null) {
            Entity entity = org.bukkit.Bukkit.getEntity(mob.getEntityUuid());
            if (entity != null) {
                entity.remove();
            }
        }
    }
}