package me.npcspawner.npcspawner.command;

import br.seuplugin.npcspawner.NpcSpawnerPlugin;
import br.seuplugin.npcspawner.manager.FlagManager;
import br.seuplugin.npcspawner.ui.MobEditorUI;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MobEditarCommand implements CommandExecutor {

    private final NpcSpawnerPlugin plugin;
    private final FlagManager flagManager;

    public MobEditarCommand(NpcSpawnerPlugin plugin, FlagManager flagManager) {
        this.plugin = plugin;
        this.flagManager = flagManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Apenas jogadores");
            return true;
        }

        Player player = (Player) sender;

        if (args.length < 1) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("messages.usage_edit")));
            return true;
        }

        String flag = args[0];

        if (!flagManager.exists(flag)) {
            String msg = plugin.getConfig().getString("messages.flag_not_found").replace("%flag%", flag);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
            return true;
        }

        String msg = plugin.getConfig().getString("messages.ui_opened".replace("%flag%", flag);
        player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
        MobEditorUI.openEditor(player, flag);

        return true;
    }
}