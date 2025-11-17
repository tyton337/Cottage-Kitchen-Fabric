package com.faefeather.cottagekitchen.screen;

import com.faefeather.cottagekitchen.block.entity.FridgeBlockEntity;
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

public class FridgeScreenHandler extends ScreenHandler {
  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  public final FridgeBlockEntity blockEntity;

  public FridgeScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory, inventory.player.getWorld().getBlockEntity(buf.readBlockPos()),
        new ArrayPropertyDelegate(54));
  }

  public FridgeScreenHandler(int syncId, PlayerInventory playerInventory,
                             BlockEntity blockEntity, PropertyDelegate arrayPropertyDelegate) {
    super(ModScreenHandlers.FRIDGE_SCREEN_HANDLER, syncId);
    checkSize((Inventory) blockEntity, 54);
    this.inventory = ((Inventory) blockEntity);
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = arrayPropertyDelegate;
    this.blockEntity = ((FridgeBlockEntity) blockEntity);

    this.addSlot(new Slot(inventory, 0, 8, 30));
    this.addSlot(new Slot(inventory, 1, 26, 30));
    this.addSlot(new Slot(inventory, 2, 44, 30));
    this.addSlot(new Slot(inventory, 3, 62, 30));
    this.addSlot(new Slot(inventory, 4, 80, 30));
    this.addSlot(new Slot(inventory, 5, 98, 30));
    this.addSlot(new Slot(inventory, 6, 116, 30));
    this.addSlot(new Slot(inventory, 7, 134, 30));
    this.addSlot(new Slot(inventory, 8, 152, 30));

    this.addSlot(new Slot(inventory, 9, 8, 48));
    this.addSlot(new Slot(inventory, 10, 26, 48));
    this.addSlot(new Slot(inventory, 11, 44, 48));
    this.addSlot(new Slot(inventory, 12, 62, 48));
    this.addSlot(new Slot(inventory, 13, 80, 48));
    this.addSlot(new Slot(inventory, 14, 98, 48));
    this.addSlot(new Slot(inventory, 15, 116, 48));
    this.addSlot(new Slot(inventory, 16, 134, 48));
    this.addSlot(new Slot(inventory, 17, 152, 48));

    this.addSlot(new Slot(inventory, 18, 8, 66));
    this.addSlot(new Slot(inventory, 19, 26, 66));
    this.addSlot(new Slot(inventory, 20, 44, 66));
    this.addSlot(new Slot(inventory, 21, 62, 66));
    this.addSlot(new Slot(inventory, 22, 80, 66));
    this.addSlot(new Slot(inventory, 23, 98, 66));
    this.addSlot(new Slot(inventory, 24, 116, 66));
    this.addSlot(new Slot(inventory, 25, 134, 66));
    this.addSlot(new Slot(inventory, 26, 152, 66));

    this.addSlot(new Slot(inventory, 27, 8, 84));
    this.addSlot(new Slot(inventory, 28, 26, 84));
    this.addSlot(new Slot(inventory, 29, 44, 84));
    this.addSlot(new Slot(inventory, 30, 62, 84));
    this.addSlot(new Slot(inventory, 31, 80, 84));
    this.addSlot(new Slot(inventory, 32, 98, 84));
    this.addSlot(new Slot(inventory, 33, 116, 84));
    this.addSlot(new Slot(inventory, 34, 134, 84));
    this.addSlot(new Slot(inventory, 35, 152, 84));

    this.addSlot(new Slot(inventory, 36, 8, 102));
    this.addSlot(new Slot(inventory, 37, 26, 102));
    this.addSlot(new Slot(inventory, 38, 44, 102));
    this.addSlot(new Slot(inventory, 39, 62, 102));
    this.addSlot(new Slot(inventory, 40, 80, 102));
    this.addSlot(new Slot(inventory, 41, 98, 102));
    this.addSlot(new Slot(inventory, 42, 116, 102));
    this.addSlot(new Slot(inventory, 43, 134, 102));
    this.addSlot(new Slot(inventory, 44, 152, 102));

    this.addSlot(new Slot(inventory, 45, 8, 120));
    this.addSlot(new Slot(inventory, 46, 26, 120));
    this.addSlot(new Slot(inventory, 47, 44, 120));
    this.addSlot(new Slot(inventory, 48, 62, 120));
    this.addSlot(new Slot(inventory, 49, 80, 120));
    this.addSlot(new Slot(inventory, 50, 98, 120));
    this.addSlot(new Slot(inventory, 51, 116, 120));
    this.addSlot(new Slot(inventory, 52, 134, 120));
    this.addSlot(new Slot(inventory, 53, 152, 120));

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
