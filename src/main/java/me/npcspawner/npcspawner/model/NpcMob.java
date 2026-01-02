package me.npcspawner.npcspawner.model;

import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import java.util.UUID;

public class NpcMob {
    private String flag;
    private EntityType type;
    private Location location;
    private String customName;
    private UUID entityUuid;

    public NpcMob(String flag, EntityType type, Location location, String customName) {
        this.flag = flag;
        this.type = type;
        this.location = location;
        this.customName = customName;
    }

    public String getFlag() { return flag; }
    public EntityType getType() { return type; }
    public Location getLocation() { return location; }
    public String getCustomName() { return customName; }

    public UUID getEntityUuid() { return entityUuid; }
    public void setEntityUuid(UUID entityUuid) { this.entityUuid = entityUuid; }
}