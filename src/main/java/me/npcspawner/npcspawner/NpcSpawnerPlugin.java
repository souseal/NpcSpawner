package me.npcspawner.npcspawner;

import br.seuplugin.npcspawner.command.MobEditarCommand;
import br.seuplugin.npcspawner.command.SpawnMobCommand;
import br.seuplugin.npcspawner.manager.FlagManager;
import br.seuplugin.npcspawner.manager.MobManager;
import br.seuplugin.npcspawner.storage.MobStorage;
import org.bukkit.plugin.java.JavaPlugin;

public class NpcSpawnerPlugin extends JavaPlugin {

    private FlagManager flagManager;
    private MobManager mobManager;
    private MobStorage mobStorage;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.flagManager = new FlagManager();
        this.mobManager = new MobManager(flagManager);
        this.mobStorage = new MobStorage(this);

        mobStorage.loadMobs(flagManager);

        mobManager.removeAllEntities();
        mobManager.spawnAll();

        getCommand("spawnmob").setExecutor(new SpawnMobCommand(this, flagManager, mobManager));
        getCommand("mobedit").setExecutor(new MobEditarCommand(this, flagManager));

        getLogger().info("NpcSpawner ativo")
    }

    @Override
    public void onDisable() {
        mobStorage.saveMobs(flagManager);

        if (mobManager != null) {
            mobManager.removeAllEntities();
        }

        getLogger().info("NpcSpawner desativado");
    }
}