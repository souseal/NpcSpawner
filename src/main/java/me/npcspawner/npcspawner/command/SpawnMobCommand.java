package me.npcspawner.npcspawner.command;

import br.seuplugin.npcspawner.NpcSpawnerPlugin;
import br.seuplugin.npcspawner.manager.FlagManager;
import br.seuplugin.npcspawner.manager.MobManager;
import br.seuplugin.npcspawner.model.NpcMob;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class SpawnMobCommand implements CommandExecutor {
    private final NpcSpawnerPlugin plugin;
    private final FlagManager flagManager;
    private final MobManager mobManager;

    public SpawnMobCommand(NpcSpawnerPlugin plugin, FlagManager flagManager, MobManager mobManager) {
        this.plugin = plugin;
        this.flagManager = flagManager;
        this.mobManager = mobManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command commmand, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Apenas jogadores podem usar esse comando");
            return true;
        }

        Player player = (Player) sender;

        if (args.length < 2) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString()));
            return true;
        }

        String mobTypeStr = args[0].toUpperCase();
        String flag = args[1];

        if (flagManager.exists(flag)) {
            String msg = plugin.getConfig().getString("messages.flag_exists").replace("%flag%", flag);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
            return true;
        }

        EntityType type;
        try {
            type = EntityType.valueOf(mobTypeStr);
        } catch (IllegalArgumentExecption e) {
            player.translateAlternateColorCodes('&', plugin.getConfig().getString("messages.invalid_mob")));
            return true;
        }

        String customName = null;
        if (args.length > 2) {
            customName = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        }

        Location loc = player.getLocation();
        NpcMob newMob = new NpcMob(flag, type, loc, customName);

        flagManager.register(flag, newMob);
        mobManager.spawnMob(newMob);

        String msg = plugin.getConfig().getString("messages.mob_spawned").replace("%flag%", flag);
        player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));

        return true;
    }
}