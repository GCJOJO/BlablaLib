package io.github.gcjojo.blablalib.network;

import dev.architectury.networking.NetworkManager;
import io.github.gcjojo.blablalib.BlablaLibClient;
import io.github.gcjojo.blablalib.client.gui.DialogueScreen;
import io.github.gcjojo.blablalib.network.payloads.DialogueActionsPayload;
import io.github.gcjojo.blablalib.network.payloads.DialogueSpeakersPayload;
import io.github.gcjojo.blablalib.network.payloads.NPCVisualStatePayload;
import io.github.gcjojo.blablalib.network.payloads.OpenDialoguePayload;
import net.minecraft.client.Minecraft;

public class BlablaLibClientNetwork {
    public static void registerClientPackets() {
        NetworkManager.registerReceiver(NetworkManager.Side.S2C, OpenDialoguePayload.TYPE, OpenDialoguePayload.STREAM_CODEC, (payload, context) -> {
            if (payload.dialogueId() != null)
                context.queue(() -> Minecraft.getInstance().setScreen(new DialogueScreen(payload.dialogueId())));
        });

        NetworkManager.registerReceiver(NetworkManager.Side.S2C, DialogueActionsPayload.TYPE, DialogueActionsPayload.STREAM_CODEC, (payload, context) -> {
            context.queue(() -> {
                if(!(Minecraft.getInstance().screen instanceof DialogueScreen dialogueScreen)) return;
                dialogueScreen.receiveActions(payload.actions());
            });
        });

        NetworkManager.registerReceiver(NetworkManager.Side.S2C, DialogueSpeakersPayload.TYPE, DialogueSpeakersPayload.STREAM_CODEC, (payload, context) -> {
            context.queue(() -> {
                if(!(Minecraft.getInstance().screen instanceof DialogueScreen dialogueScreen)) return;
                dialogueScreen.receiveSpeakers(payload.speakers());
            });
        });

        NetworkManager.registerReceiver(NetworkManager.Side.S2C, NPCVisualStatePayload.TYPE, NPCVisualStatePayload.STREAM_CODEC, (payload, context) -> {
            context.queue(() ->
                    BlablaLibClient.dirtyNpcClientStates.put(payload.entityId(), payload.newVisualState())
            );
        });
    }
}
