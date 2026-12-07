package com.fae_feather.cottage_kitchen.screen;

import com.fae_feather.cottage_kitchen.block.entity.CabinetBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.Nullable;

public class CabinetScreenHandler extends ScreenHandler {
  private final Inventory inventory;
  @Nullable
  public final CabinetBlockEntity blockEntity;

  public CabinetScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory,
        inventory.player.getWorld().getBlockEntity(buf.readBlockPos()) instanceof CabinetBlockEntity be ? be : null);
  }

  // blockEntity may be null on the client if it hasn't loaded yet; slots then show an empty placeholder.
  public CabinetScreenHandler(int syncId, PlayerInventory playerInventory, @Nullable CabinetBlockEntity blockEntity) {
    super(ModScreenHandlers.CABINET_SCREEN_HANDLER, syncId);
    this.blockEntity = blockEntity;
    this.inventory = blockEntity != null ? blockEntity : new SimpleInventory(CabinetBlockEntity.SIZE);
    checkSize(inventory, CabinetBlockEntity.SIZE);
    inventory.onOpen(playerInventory.player);

    for (int row = 0; row < CabinetBlockEntity.ROWS; row++) {
      for (int col = 0; col < CabinetBlockEntity.COLUMNS; col++) {
        this.addSlot(new Slot(inventory, col + row * CabinetBlockEntity.COLUMNS, 62 + col * 18, 34 + row * 18));
      }
    }
    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
  }

  @Override
  public ItemStack quickMove(PlayerEntity player, int invSlot) {
    ItemStack newStack = ItemStack.EMPTY;
    Slot slot = this.slots.get(invSlot);
    if (slot != null && slot.hasStack()) {
      ItemStack originalStack = slot.getStack();
      newStack = originalStack.copy();
      if (invSlot < this.inventory.size()) {
        if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
          return ItemStack.EMPTY;
        }
      } else if (!this.insertItem(originalStack, 0, this.inventory.size(), false)) {
        return ItemStack.EMPTY;
      }

      if (originalStack.isEmpty()) {
        slot.setStack(ItemStack.EMPTY);
      } else {
        slot.markDirty();
      }
    }
    return newStack;
  }

  @Override
  public boolean canUse(PlayerEntity player) {
    return this.inventory.canPlayerUse(player);
  }

  @Override
  public void onClosed(PlayerEntity player) {
    super.onClosed(player);
    this.inventory.onClose(player);
  }

  private void addPlayerInventory(PlayerInventory playerInventory) {
    for (int i = 0; i < 3; ++i)
      for (int l = 0; l < 9; ++l)
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i)
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
  }
}