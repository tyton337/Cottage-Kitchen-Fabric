package com.faefeather.cottagekitchen.screen;

import com.faefeather.cottagekitchen.block.entity.StoveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class StoveScreenHandler extends ScreenHandler {
  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  public final StoveBlockEntity blockEntity;

  public StoveScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()),
        new ArrayPropertyDelegate(9));
  }

  public StoveScreenHandler(int syncId, PlayerInventory playerInventory,
                            BlockEntity blockEntity, PropertyDelegate arrayPropertyDelegate) {
    super(ModScreenHandlers.STOVE_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, 9);
    this.inventory = ((Inventory) blockEntity);
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = arrayPropertyDelegate;
    this.blockEntity = ((StoveBlockEntity) blockEntity);

    this.addSlot(new Slot(inventory, 0, 34, 6));
    this.addSlot(new Slot(inventory, 1, 54, 6));
    this.addSlot(new Slot(inventory, 2, 34, 26));
    this.addSlot(new Slot(inventory, 3, 54, 26));
    this.addSlot(new Slot(inventory, 4, 44, 63));
    this.addSlot(new Slot(inventory, 5, 108, 25));
    this.addSlot(new Slot(inventory, 6, 108, 25));
    this.addSlot(new Slot(inventory, 7, 128, 45));
    this.addSlot(new Slot(inventory, 8, 128, 45));

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
    addProperties(arrayPropertyDelegate);
  }

  public boolean isCrafting() {
    return propertyDelegate.get(0) > 0;
  }

  public int getScaledProgress() {
    int progress0 = this.propertyDelegate.get(0);
    int progress1 = this.propertyDelegate.get(1);
    int progress2 = this.propertyDelegate.get(2);
    int progress3 = this.propertyDelegate.get(3);
    int fuel = this.propertyDelegate.get(4);
    int maxProgress5 = this.propertyDelegate.get(5);
    int maxProgress6 = this.propertyDelegate.get(6);
    int maxProgress7 = this.propertyDelegate.get(7);
    int maxProgress8 = this.propertyDelegate.get(8);
    int progressArrowSize = 22;

    List<Integer> progress = new ArrayList<>();
    progress.add(progress0);
    progress.add(progress1);
    progress.add(progress2);
    progress.add(progress3);
    int index = progress.indexOf(Collections.min(progress));
    switch (index) {
      case 0:
        return maxProgress5 != 0 && progress0 != 0 ? progress0 * progressArrowSize / maxProgress5 : 0;
      case 1:
        return maxProgress6 != 0 && progress1 != 0 ? progress1 * progressArrowSize / maxProgress6 : 0;
      case 2:
        return maxProgress7 != 0 && progress2 != 0 ? progress2 * progressArrowSize / maxProgress7 : 0;
      case 3:
        return maxProgress8 != 0 && progress3 != 0 ? progress3 * progressArrowSize / maxProgress8 : 0;
    }
    return 0;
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

  private void addPlayerInventory(PlayerInventory playerInventory) {
    for (int i = 0; i < 3; ++i) {
      for (int l = 0; l < 9; ++l) {
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
      }
    }
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i) {
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
    }
  }
}
