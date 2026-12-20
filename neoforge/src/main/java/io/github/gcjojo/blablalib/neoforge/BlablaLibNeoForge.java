package io.github.gcjojo.blablalib.neoforge;

import io.github.gcjojo.blablalib.BlablaLib;
import io.github.gcjojo.blablalib.BlablaLibClient;
import io.github.gcjojo.blablalib.client.ClientModEvents;
import io.github.gcjojo.blablalib.client.NPCRenderer;
import io.github.gcjojo.blablalib.client.NpcModelReloadListener;
import io.github.gcjojo.blablalib.commands.DialogueCommand;
import io.github.gcjojo.blablalib.entities.BlablaLibEntityTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(BlablaLib.MOD_ID)
public final class BlablaLibNeoForge {
    public BlablaLibNeoForge(ModContainer container) {
        // Run our common setup.
        BlablaLib.init();

        container.registerConfig(ModConfig.Type.COMMON, BlablaLibNeoForgeConfig.CONFIG_SPEC);
        NeoForge.EVENT_BUS.register(new EventHandler());
    }

    public static class EventHandler {
        @SubscribeEvent
        public void onRegisterCommands(RegisterCommandsEvent event) {
            DialogueCommand.register(event.getDispatcher());
        }
    }

    @Mod(value = BlablaLib.MOD_ID, dist = Dist.CLIENT)
    public static class BlablaLibClientNeoForge {
        public BlablaLibClientNeoForge(IEventBus modEventBus, ModContainer container) {
            BlablaLibClient.initClient();
            ClientModEvents.registerClientModEvents();
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

            modEventBus.addListener(BlablaLibClientNeoForge::registerRenderers);
            modEventBus.addListener(BlablaLibClientNeoForge::registerReloadListeners);
        }

        private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(BlablaLibEntityTypes.NPC_TYPE.get(), NPCRenderer::new);
        }

        private static void registerReloadListeners(RegisterClientReloadListenersEvent event) {
            event.registerReloadListener(new NpcModelReloadListener());
        }
    }
}
