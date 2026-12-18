package de.maxhenkel.corpse.gui;

import de.maxhenkel.corpse.entities.CorpseEntity;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

import javax.annotation.Nullable;

public class CorpseAdditionalItemsContainerProvider implements MenuProvider {

    private CorpseEntity corpse;
    private boolean editable, history;

    public CorpseAdditionalItemsContainerProvider(CorpseEntity corpse, boolean editable, boolean history) {
        this.corpse = corpse;
        this.editable = editable;
        this.history = history;
    }

    @Override
    public Component getDisplayName() {
        return corpse.getDisplayName();
    }

    @Override
    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
        buffer.writeBoolean(history);
        buffer.writeBoolean(corpse.isAdditionalInventoryEmpty());
        if (history) {
            buffer.writeNbt(corpse.getDeath().write(buffer.registries(), false));
        } else {
            buffer.writeUUID(corpse.getUUID());
        }
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInventory, Player playerEntity) {
        return new CorpseAdditionalContainer(id, playerInventory, corpse, editable, history);
    }
}