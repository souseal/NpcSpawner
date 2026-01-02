package me.npcspawner.npcspawner.storage;

import me.npcspawner.npcspawner.NpcSpawnerPlugin;
import me.npcspawner.npcspawner.manager.FlagManager;
import me.npcspawner.npcspawner.model.NpcMob;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;

import java.io.File;
import java.io.IOException;

public class MobStorage {

    private final NpcSpawnerPlugin plugin;
    private File file;
    private FileConfiguration config;

    public MobStorage(NpcSpawnerPlugin plugin) {
        this.plugin = plugin;
        createFile();
    }

    private void createFile() {
        file = new File(plugin.getDataFolder(), "data/mobs.yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        config = YamlConfiguration.loadConfiguration(file);
    }

    public void saveMobs(FlagManager flagManager) {
        config.set("mobs", null);

        for (NpcMob : flagManager.getAllMobs().values()); {
            String path = "mobs." + mob.getFlag();
            config.set(path + ".type", mob.getType().name());
            config.set(path + ".name", mob.getCustomName());

            Location loc = mob.getLocation();
            config.set(path + ".location.world", loc.getWorld().getName());
            config.set(path + ".location.x", loc.getX());
            config.set(path + ".location.y", loc.getY());
            config.set(path + ".location.z", loc.getZ());
            config.set(path + ".location.yaw", loc.getYaw());
            config.set(path + ".location.pitch", loc.get.pitch());
        }
        try {
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("Nao foi possivel salvar mobs.yml");
            e.printStackTrace();
        }
    }

    public void loadMobs(FlagManager flagManager) {
        if (!config.contains("mobs")) return;

        ConfigurationSection mobsSection = config.getConfigurationSection("mobs");
        if (mobsSection == null) return;

        for (String flag : mobsSection.getKeys(false)) {
            String typeStr = mobsSection.getString(flag + ".type");
            String customName = mobsSection.getString(flag + ".name");

            String worldName = mobsSection.getDouble(flag + ".location.world");
            double x = mobsSection.getDouble(flag + ".location.x");
            double y = mobsSection.getDouble(flag + ".location.y");
            double z = mobsSection.getDouble(flag + ".location.z");
            float yaw = (float) mobsSection.getDouble(flag + ".location.yaw");
            float pitch = (float) mobsSection.getDouble(flag + ".location.pitch");

            World world == Bukkit.getWorld(worldName);
            if (world == null) continue;

            Location loc = new Location(world, x, y, z, yaw, pitch);
            EntityType type = EntityType.valueOf(typeStr);

            NpcMob mob = new NpcMob(flag, type, loc, customName);
            flagManager.register(flag, mob)
        }
    }
}