package de.maxhenkel.corpse;

import de.maxhenkel.corpse.entities.CorpseRenderer;
import de.maxhenkel.corpse.events.KeyEvents;
import de.maxhenkel.corpse.gui.*;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
import org.lwjgl.sdl.SDLScancode;

@Mod(value = CorpseMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = CorpseMod.MODID, value = Dist.CLIENT)
public class CorpseClientMod {

    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(CorpseMod.MODID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(CorpseMod.MODID);

    public static KeyMapping KEY_DEATH_HISTORY;

    public CorpseClientMod(IEventBus eventBus) {
        ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);

        MENU_SCREENS.<CorpseAdditionalContainer, CorpseAdditionalScreen>registerScreen(CorpseMod.CONTAINER_TYPE_CORPSE_ADDITIONAL_ITEMS, (container, inv, title) -> new CorpseAdditionalScreen(container.getCorpse(), inv, container, title));
        MENU_SCREENS.<CorpseInventoryContainer, CorpseInventoryScreen>registerScreen(CorpseMod.CONTAINER_TYPE_CORPSE_INVENTORY, (container, inv, title) -> new CorpseInventoryScreen(container.getCorpse(), inv, container, title));

        ENTITY_RENDERERS.registerRenderer(CorpseMod.CORPSE_ENTITY_TYPE, CorpseRenderer::new);
    }

    @SubscribeEvent
    static void clientSetup(FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(new KeyEvents());
    }

    @SubscribeEvent
    static void onRegisterKeyBinds(RegisterKeyMappingsEvent event) {
        KEY_DEATH_HISTORY = new KeyMapping("key.corpse.death_history", SDLScancode.SDL_SCANCODE_U, KeyMapping.Category.MISC);
        event.register(KEY_DEATH_HISTORY);
    }

}
