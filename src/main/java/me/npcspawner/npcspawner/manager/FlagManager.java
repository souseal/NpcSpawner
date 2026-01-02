package me.npcspawner.npcspawner.manager;

import br.seuplugin.npcspawner.model.NpcMob;
import java.util.HashMap;
import java.util.Map;

public class FlagManager {

    private final Map<String, NpcMob> npcRegistry = new HashMap<>();

    public boolean exists(String flag) {
        return npcRegistry.containsKey(flag);
    }

    public void register(String flag, NpcMob mob) {
        npcRegistry.put(flag, mob);
    }

    public NpcMob getMobByFlag(String flag) {
        return npcRegistry.get(flag);
    }

    public Map<String. NpcMob> getAllNpcs() {
        return npcRegistry;
    }

    public void clear() {
        npcRegistry.clear();
    }
}