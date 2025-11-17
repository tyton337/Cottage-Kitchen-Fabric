
package com.faefeather.cottagekitchen.screen;

import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class CabinetScreenHandler extends ScreenHandler {
  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  public final CabinetBlockEntity blockEntity;

  public CabinetScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()),
        new ArrayPropertyDelegate(15));
  }

  public CabinetScreenHandler(int syncId, PlayerInventory playerInventory,
                              BlockEntity blockEntity, PropertyDelegate arrayPropertyDelegate) {
    super(ModScreenHandlers.CABINET_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, 15);
    this.inventory = ((Inventory) blockEntity);
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = arrayPropertyDelegate;
    this.blockEntity = ((CabinetBlockEntity) blockEntity);

    this.addSlot(new Slot(inventory, 0, 44, 66));
    this.addSlot(new Slot(inventory, 1, 62, 66));
    this.addSlot(new Slot(inventory, 2, 80, 66));
    this.addSlot(new Slot(inventory, 3, 98, 66));
    this.addSlot(new Slot(inventory, 4, 116, 66));

    this.addSlot(new Slot(inventory, 5, 44, 84));
    this.addSlot(new Slot(inventory, 6, 62, 84));
    this.addSlot(new Slot(inventory, 7, 80, 84));
    this.addSlot(new Slot(inventory, 8, 98, 84));
    this.addSlot(new Slot(inventory, 9,  116, 84));

    this.addSlot(new Slot(inventory, 10, 44, 102));
    this.addSlot(new Slot(inventory, 11, 62, 102));
    this.addSlot(new Slot(inventory, 12, 80, 102));
    this.addSlot(new Slot(inventory, 13, 98, 102));
    this.addSlot(new Slot(inventory, 14, 116, 102));

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
    addProperties(arrayPropertyDelegate);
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
