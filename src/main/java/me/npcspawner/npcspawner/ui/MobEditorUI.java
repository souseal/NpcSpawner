package me.npcspawner.npcspawner.ui;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class MobEditorUI {
    public static void openEditor(Player player, String flag) {
        Inventory inv = Bukkit.createInventory(null, 27, "Editando: " + flag);

        player.openInventory(inv);
    }
}