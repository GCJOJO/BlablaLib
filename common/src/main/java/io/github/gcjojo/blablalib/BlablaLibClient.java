package io.github.gcjojo.blablalib;

import dev.architectury.event.events.client.ClientTickEvent;
import io.github.gcjojo.blablalib.entities.NPC;
import io.github.gcjojo.blablalib.network.BlablaLibClientNetwork;
import io.github.gcjojo.blablalib.npc.NPCVisualState;
import net.minecraft.world.entity.Entity;

import java.util.*;

public class BlablaLibClient {
    public static final Map<UUID, NPCVisualState> dirtyNpcClientStates = new HashMap<>();

    public static void initClient() {
        BlablaLibClientNetwork.registerClientPackets();

        ClientTickEvent.CLIENT_LEVEL_PRE.register(level -> {
            List<UUID> modifiedNpcs = new ArrayList<>();

            for (Entity entity : level.entitiesForRendering()) {
                for(UUID npcId : dirtyNpcClientStates.keySet()) {
                    if (entity.getUUID().equals(npcId)) {
                        if(entity instanceof NPC npc) {
                            npc.setClientState(dirtyNpcClientStates.get(npcId));
                            modifiedNpcs.add(npcId);
                            break;
                        }
                    }
                }
            }

            modifiedNpcs.forEach(dirtyNpcClientStates::remove);
        });
    }
}
